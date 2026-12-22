package com.example.ui.auth

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import android.util.Patterns
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.GetCredentialUnsupportedException
import androidx.credentials.exceptions.NoCredentialException
import com.example.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.security.MessageDigest

private const val TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL =
    "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL"

const val EXPECTED_DEBUG_SHA1 = "9F:69:49:6B:34:EE:E6:58:9A:2C:AD:49:34:07:66:B0:08:7B:44:4C"

data class AuthErrorInfo(
    val message: String,
    val sha1Hint: String? = null
)

tailrec fun Context?.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Suppress("DEPRECATION")
fun getAppSigningSha1(context: Context): String? {
    return try {
        val pm = context.packageManager
        val pkgName = context.packageName
        val certBytes = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val info = pm.getPackageInfo(pkgName, PackageManager.GET_SIGNING_CERTIFICATES)
            val signingInfo = info.signingInfo ?: return null
            val sigs = if (signingInfo.hasMultipleSigners()) {
                signingInfo.apkContentsSigners
            } else {
                signingInfo.signingCertificateHistory
            }
            sigs.firstOrNull()?.toByteArray()
        } else {
            val info = pm.getPackageInfo(pkgName, PackageManager.GET_SIGNATURES)
            info.signatures?.firstOrNull()?.toByteArray()
        } ?: return null

        val digest = MessageDigest.getInstance("SHA-1").digest(certBytes)
        digest.joinToString(":") { "%02X".format(it) }
    } catch (e: Exception) {
        Log.w("Auth", "Could not read signing SHA-1: ${e.message}")
        null
    }
}

private fun isConfigErrorMessage(raw: String): Boolean {
    val lower = raw.lowercase()
    return listOf(
        "developer", "28444", "10:", "reauth", "misconfig",
        "mismatch", "not allowed", "not configured", "sha", "certificate",
        "caller", "signature", "oauth", "client id", "audience"
    ).any { lower.contains(it) }
}

private fun extractGoogleToken(cred: androidx.credentials.Credential): String? {
    if (cred is CustomCredential &&
        (cred.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL || cred.type == TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL)
    ) {
        return GoogleIdTokenCredential.createFrom(cred.data).idToken
    }
    return null
}

fun attemptAutoSignIn(
    context: Context,
    credentialManager: CredentialManager,
    onAuthSuccess: () -> Unit,
    onUnauthenticated: () -> Unit,
    scope: CoroutineScope
) {
    if (Firebase.auth.currentUser != null) {
        onAuthSuccess()
        return
    }
    val activity = context.findActivity() ?: run {
        onUnauthenticated()
        return
    }
    val clientId = try {
        context.getString(R.string.default_web_client_id)
    } catch (_: Exception) {
        onUnauthenticated()
        return
    }
    val googleIdOption = GetGoogleIdOption.Builder()
        .setFilterByAuthorizedAccounts(true)
        .setServerClientId(clientId)
        .setAutoSelectEnabled(true)
        .build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()
    scope.launch {
        try {
            val cred = credentialManager.getCredential(activity, request).credential
            val token = extractGoogleToken(cred)
            if (!token.isNullOrBlank()) {
                Firebase.auth.signInWithCredential(GoogleAuthProvider.getCredential(token, null)).await()
                onAuthSuccess()
            } else {
                onUnauthenticated()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            onUnauthenticated()
        }
    }
}

fun onGoogleSignInClicked(
    context: Context,
    credentialManager: CredentialManager,
    isArabic: Boolean,
    onAuthSuccess: () -> Unit,
    onAuthError: (AuthErrorInfo) -> Unit,
    scope: CoroutineScope,
    onAuthCancelled: () -> Unit = {}
) {
    val activity = context.findActivity() ?: run {
        onAuthError(
            AuthErrorInfo(
                if (isArabic) "تعذر فتح تسجيل الدخول بـ Google من هذا السياق."
                else "Unable to launch Google Sign-In without an Activity context."
            )
        )
        return
    }
    val clientId = try {
        context.getString(R.string.default_web_client_id)
    } catch (_: Exception) {
        onAuthError(
            AuthErrorInfo(
                if (isArabic) "ملف google-services.json أو default_web_client_id غير موجود في هذه النسخة."
                else "Google Sign-In configuration missing: default_web_client_id not found in this build.",
                sha1Hint = getAppSigningSha1(context)
            )
        )
        return
    }

    val signInOption = GetSignInWithGoogleOption.Builder(serverClientId = clientId).build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(signInOption)
        .build()

    scope.launch {
        try {
            val cred = credentialManager.getCredential(activity, request).credential
            val token = extractGoogleToken(cred)
            if (!token.isNullOrBlank()) {
                Firebase.auth.signInWithCredential(GoogleAuthProvider.getCredential(token, null)).await()
                onAuthSuccess()
            } else {
                onAuthError(
                    AuthErrorInfo(
                        if (isArabic) "نوع بيانات الاعتماد المستلم غير متوقع (${cred.type})."
                        else "Unexpected credential type returned (${cred.type})."
                    )
                )
            }
        } catch (e: GetCredentialCancellationException) {
            val rawMsg = listOfNotNull(e.errorMessage?.toString(), e.message).joinToString(" | ")
            Log.w("Auth", "Google Sign-In flow cancelled or rejected: type=${e.type} msg=$rawMsg", e)
            val appSha1 = getAppSigningSha1(context)
            val sha1Mismatch = appSha1 != null && !appSha1.equals(EXPECTED_DEBUG_SHA1, ignoreCase = true)
            if (isConfigErrorMessage(rawMsg) || sha1Mismatch) {
                val msg = if (isArabic) {
                    "رفضت Google إتمام تسجيل الدخول بعد اختيار الحساب بسبب عدم تطابق بصمة SHA-1 للتطبيق مع Firebase. أضف البصمة بالأسفل في Firebase Console أو وقّع النسخة بملف debug.keystore الأصلي."
                } else {
                    "Google rejected sign-in after account selection because this APK's SHA-1 does not match Firebase. Add the SHA-1 below in Firebase Console or build with the original debug.keystore."
                }
                onAuthError(AuthErrorInfo(msg, sha1Hint = appSha1))
            } else {
                onAuthCancelled()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: NoCredentialException) {
            Log.e("Auth", "No Google credential available", e)
            val msg = if (isArabic) {
                "لا يوجد حساب Google متاح على هذا الجهاز أو أن خدمات Google Play بحاجة لتحديث. يمكنك الدخول بالبريد الإلكتروني أو كضيف."
            } else {
                "No Google account credential is available on this device. You can sign in with Email/Password or continue as Guest."
            }
            onAuthError(AuthErrorInfo(msg))
        } catch (e: GetCredentialUnsupportedException) {
            Log.e("Auth", "Credential Manager unsupported", e)
            onAuthError(
                AuthErrorInfo(
                    if (isArabic) "تسجيل الدخول عبر Credential Manager غير مدعوم على هذا الجهاز."
                    else "Credential Manager is not supported on this device. Use Email/Password or Guest mode."
                )
            )
        } catch (e: GetCredentialException) {
            val rawMsg = listOfNotNull(e.errorMessage?.toString(), e.message).joinToString(" | ")
            Log.e("Auth", "GetCredentialException: type=${e.type} msg=$rawMsg", e)
            val appSha1 = getAppSigningSha1(context)
            val showSha1 = isConfigErrorMessage(rawMsg) || (appSha1 != null && !appSha1.equals(EXPECTED_DEBUG_SHA1, ignoreCase = true))
            val msg = if (showSha1) {
                if (isArabic) {
                    "تعذر إكمال تسجيل الدخول بـ Google بسبب إعدادات OAuth / SHA-1 في Firebase.\n($rawMsg)"
                } else {
                    "Google Sign-In failed due to Firebase OAuth / SHA-1 configuration.\n($rawMsg)"
                }
            } else {
                rawMsg.ifBlank {
                    if (isArabic) "فشل تسجيل الدخول بحساب Google." else "Google Sign-In failed."
                }
            }
            onAuthError(AuthErrorInfo(msg, sha1Hint = if (showSha1) appSha1 else null))
        } catch (e: FirebaseAuthException) {
            Log.e("Auth", "Firebase signInWithCredential failed: ${e.errorCode} ${e.message}", e)
            onAuthError(AuthErrorInfo(mapFirebaseAuthError(e, isArabic)))
        } catch (e: FirebaseNetworkException) {
            Log.e("Auth", "Network error during Google Sign-In", e)
            onAuthError(
                AuthErrorInfo(
                    if (isArabic) "تحقق من اتصال الإنترنت وحاول مرة أخرى."
                    else "Network error. Please check your internet connection and try again."
                )
            )
        } catch (e: Exception) {
            Log.e("Auth", "Google Sign-In failed", e)
            onAuthError(
                AuthErrorInfo(
                    e.localizedMessage ?: if (isArabic) "فشل تسجيل الدخول." else "Sign in failed."
                )
            )
        }
    }
}

fun signInWithEmailPassword(
    email: String,
    password: String,
    isArabic: Boolean,
    scope: CoroutineScope,
    onSuccess: () -> Unit,
    onError: (AuthErrorInfo) -> Unit
) {
    val cleanEmail = email.trim()
    if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
        onError(
            AuthErrorInfo(
                if (isArabic) "من فضلك أدخل بريداً إلكترونياً صحيحاً."
                else "Please enter a valid email address."
            )
        )
        return
    }
    if (password.isEmpty()) {
        onError(
            AuthErrorInfo(
                if (isArabic) "من فضلك أدخل كلمة المرور."
                else "Please enter your password."
            )
        )
        return
    }
    scope.launch {
        try {
            Firebase.auth.signInWithEmailAndPassword(cleanEmail, password).await()
            onSuccess()
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseAuthException) {
            Log.e("Auth", "Email sign-in failed: ${e.errorCode}", e)
            onError(AuthErrorInfo(mapFirebaseAuthError(e, isArabic)))
        } catch (_: FirebaseNetworkException) {
            onError(
                AuthErrorInfo(
                    if (isArabic) "تحقق من اتصال الإنترنت وحاول مرة أخرى."
                    else "Network error. Please check your internet connection."
                )
            )
        } catch (e: Exception) {
            Log.e("Auth", "Email sign-in failed", e)
            onError(AuthErrorInfo(e.localizedMessage ?: "Sign in failed."))
        }
    }
}

fun registerWithEmailPassword(
    displayName: String,
    email: String,
    password: String,
    confirmPassword: String,
    isArabic: Boolean,
    scope: CoroutineScope,
    onSuccess: (verificationSent: Boolean) -> Unit,
    onError: (AuthErrorInfo) -> Unit
) {
    val cleanEmail = email.trim()
    val cleanName = displayName.trim()
    if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
        onError(
            AuthErrorInfo(
                if (isArabic) "من فضلك أدخل بريداً إلكترونياً صحيحاً."
                else "Please enter a valid email address."
            )
        )
        return
    }
    if (password.length < 6) {
        onError(
            AuthErrorInfo(
                if (isArabic) "كلمة المرور يجب أن تكون 6 أحرف على الأقل."
                else "Password must be at least 6 characters."
            )
        )
        return
    }
    if (password != confirmPassword) {
        onError(
            AuthErrorInfo(
                if (isArabic) "كلمتا المرور غير متطابقتين."
                else "Passwords do not match."
            )
        )
        return
    }
    scope.launch {
        try {
            val result = Firebase.auth.createUserWithEmailAndPassword(cleanEmail, password).await()
            val user = result.user
            if (user != null && cleanName.isNotBlank()) {
                runCatching {
                    user.updateProfile(
                        UserProfileChangeRequest.Builder()
                            .setDisplayName(cleanName.take(80))
                            .build()
                    ).await()
                }
            }
            val verificationSent = user?.let {
                runCatching { it.sendEmailVerification().await() }.isSuccess
            } ?: false
            onSuccess(verificationSent)
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseAuthException) {
            Log.e("Auth", "Email registration failed: ${e.errorCode}", e)
            onError(AuthErrorInfo(mapFirebaseAuthError(e, isArabic)))
        } catch (_: FirebaseNetworkException) {
            onError(
                AuthErrorInfo(
                    if (isArabic) "تحقق من اتصال الإنترنت وحاول مرة أخرى."
                    else "Network error. Please check your internet connection."
                )
            )
        } catch (e: Exception) {
            Log.e("Auth", "Email registration failed", e)
            onError(AuthErrorInfo(e.localizedMessage ?: "Account creation failed."))
        }
    }
}

fun sendPasswordReset(
    email: String,
    isArabic: Boolean,
    scope: CoroutineScope,
    onSuccess: (String) -> Unit,
    onError: (AuthErrorInfo) -> Unit
) {
    val cleanEmail = email.trim()
    if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
        onError(
            AuthErrorInfo(
                if (isArabic) "أدخل بريدك الإلكتروني أولاً لإرسال رابط إعادة تعيين كلمة المرور."
                else "Enter your email address first to receive a password reset link."
            )
        )
        return
    }
    scope.launch {
        try {
            Firebase.auth.sendPasswordResetEmail(cleanEmail).await()
            onSuccess(
                if (isArabic) "تم إرسال رابط إعادة تعيين كلمة المرور إلى $cleanEmail."
                else "Password reset link sent to $cleanEmail."
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseAuthException) {
            onError(AuthErrorInfo(mapFirebaseAuthError(e, isArabic)))
        } catch (e: Exception) {
            onError(AuthErrorInfo(e.localizedMessage ?: "Could not send reset email."))
        }
    }
}

fun mapFirebaseAuthError(e: FirebaseAuthException, isArabic: Boolean): String {
    return when (e.errorCode) {
        "ERROR_OPERATION_NOT_ALLOWED" ->
            if (isArabic) "تسجيل الدخول بالبريد الإلكتروني غير مُفعّل حالياً في Firebase Console. فعّله من: Authentication ← Sign-in method ← Email/Password."
            else "Email/Password sign-in is not enabled yet in Firebase Console. Enable it under Authentication → Sign-in method → Email/Password."
        "ERROR_INVALID_CREDENTIAL", "ERROR_WRONG_PASSWORD", "ERROR_USER_NOT_FOUND" ->
            if (isArabic) "البريد الإلكتروني أو كلمة المرور غير صحيحة."
            else "Incorrect email or password."
        "ERROR_EMAIL_ALREADY_IN_USE" ->
            if (isArabic) "هذا البريد الإلكتروني مسجل بالفعل. جرّب تسجيل الدخول."
            else "This email is already registered. Try signing in instead."
        "ERROR_WEAK_PASSWORD" ->
            if (isArabic) "كلمة المرور ضعيفة. استخدم 6 أحرف على الأقل."
            else "Weak password. Please use at least 6 characters."
        "ERROR_INVALID_EMAIL" ->
            if (isArabic) "صيغة البريد الإلكتروني غير صحيحة."
            else "Invalid email address format."
        "ERROR_USER_DISABLED" ->
            if (isArabic) "تم تعطيل هذا الحساب."
            else "This account has been disabled."
        "ERROR_TOO_MANY_REQUESTS" ->
            if (isArabic) "محاولات كثيرة جداً. انتظر قليلاً ثم حاول مرة أخرى."
            else "Too many attempts. Please wait a moment and try again."
        "ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL" ->
            if (isArabic) "هذا البريد مسجل بطريقة دخول أخرى (مثل Email/Password)."
            else "An account already exists with this email using a different sign-in method."
        else -> e.localizedMessage ?: (if (isArabic) "خطأ في المصادقة (${e.errorCode})." else "Authentication error (${e.errorCode}).")
    }
}

fun signOut(
    credentialManager: CredentialManager,
    scope: CoroutineScope,
    onSignOutComplete: () -> Unit = {}
) {
    scope.launch {
        withContext(NonCancellable) {
            try {
                credentialManager.clearCredentialState(ClearCredentialStateRequest())
            } catch (e: Exception) {
                Log.w("Auth", "Failed to clear credential state: ${e.message}")
            } finally {
                Firebase.auth.signOut()
                onSignOutComplete()
            }
        }
    }
}
