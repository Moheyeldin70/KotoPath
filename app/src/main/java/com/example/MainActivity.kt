package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.audio.JapaneseAudioPlayer
import com.example.data.local.KotoPathDatabase
import com.example.data.local.PreferencesStore
import com.example.data.remote.FirestoreSyncService
import com.example.data.repository.KotoPathRepository
import com.example.domain.AppLanguage
import com.example.domain.AppRoute
import com.example.domain.ThemeMode
import com.example.ui.KotoPathViewModel
import com.example.ui.auth.AuthScreen
import com.example.ui.components.AdaptiveNavScaffold
import com.example.ui.components.AppLaunchOverlay
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.GrammarScreen
import com.example.ui.screens.KanjiScreen
import com.example.ui.screens.MockExamScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PronunciationStudioScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ReadingScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.ToolsHubScreen
import com.example.ui.screens.VocabularyScreen
import com.example.ui.theme.KotoPathTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotoPathRoot()
        }
    }
}

@Composable
private fun KotoPathRoot() {
    val context = LocalContext.current.applicationContext
    val scope = rememberCoroutineScope()
    val prefs = remember { PreferencesStore(context) }
    val auth = remember { Firebase.auth }
    var currentUser by remember { mutableStateOf(auth.currentUser) }
    var preAuthLanguage by remember { mutableStateOf(AppLanguage.EN) }
    var guestModeState by remember { mutableStateOf<Boolean?>(null) }
    var showAuthScreen by remember { mutableStateOf(false) }
    var allowAutoSignIn by remember { mutableStateOf(true) }

    LaunchedEffect(prefs) {
        prefs.guestModeFlow.collect { enabled ->
            guestModeState = enabled
        }
    }

    DisposableEffect(auth) {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            currentUser = firebaseAuth.currentUser
            if (firebaseAuth.currentUser != null) {
                showAuthScreen = false
            }
        }
        auth.addAuthStateListener(listener)
        onDispose { auth.removeAuthStateListener(listener) }
    }

    val isGuestMode = guestModeState ?: return
    val user = currentUser
    var showLaunchAnimation by remember { mutableStateOf(true) }

    Box(modifier = Modifier.fillMaxSize()) {
        if ((user == null && !isGuestMode) || (showAuthScreen && user == null)) {
        KotoPathTheme(
            themeMode = ThemeMode.SYSTEM,
            accentHex = "#FF6500",
            uiLanguage = preAuthLanguage,
            explanationLanguage = preAuthLanguage
        ) {
            AuthScreen(
                onAuthSuccess = {
                    scope.launch { prefs.setGuestMode(false) }
                    showAuthScreen = false
                    currentUser = auth.currentUser
                },
                onContinueAsGuest = {
                    scope.launch { prefs.setGuestMode(true) }
                    showAuthScreen = false
                    guestModeState = true
                },
                onLanguageSelected = { preAuthLanguage = it },
                allowAutoSignIn = allowAutoSignIn && !showAuthScreen,
                onDismiss = if (isGuestMode && showAuthScreen) {
                    { showAuthScreen = false }
                } else null
            )
        }
    } else {
        val isGuest = user == null
        val sessionKey = user?.uid ?: "guest"
        key(sessionKey) {
            KotoPathApp(
                uid = user?.uid ?: "",
                isGuest = isGuest,
                displayName = user?.displayName,
                email = user?.email,
                photoUrl = user?.photoUrl?.toString(),
                onRequestSignIn = {
                    allowAutoSignIn = false
                    showAuthScreen = true
                },
                onSignedOut = {
                    allowAutoSignIn = false
                    scope.launch { prefs.setGuestMode(false) }
                    guestModeState = false
                    currentUser = null
                }
            )
        }
    }

        if (showLaunchAnimation) {
            KotoPathTheme(
                themeMode = ThemeMode.SYSTEM,
                accentHex = "#FF6500",
                uiLanguage = preAuthLanguage,
                explanationLanguage = preAuthLanguage
            ) {
                AppLaunchOverlay(
                    reducedMotion = false,
                    onFinished = { showLaunchAnimation = false }
                )
            }
        }
    }
}

@Composable
private fun KotoPathApp(
    uid: String,
    isGuest: Boolean,
    displayName: String?,
    email: String?,
    photoUrl: String?,
    onRequestSignIn: () -> Unit,
    onSignedOut: () -> Unit
) {
    val context = LocalContext.current.applicationContext
    val database = remember { KotoPathDatabase.getInstance(context) }
    val prefs = remember { PreferencesStore(context) }
    val syncService = remember { FirestoreSyncService(context) }
    val audioPlayer = remember { JapaneseAudioPlayer(context) }

    DisposableEffect(Unit) {
        onDispose { audioPlayer.release() }
    }

    val vmKey = if (isGuest) "guest" else uid
    val viewModel: KotoPathViewModel = viewModel(
        key = vmKey,
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repo = KotoPathRepository(
                    dao = database.dao(),
                    prefs = prefs,
                    remote = syncService,
                    userId = uid,
                    isGuest = isGuest,
                    assetManager = context.assets
                )
                return KotoPathViewModel(
                    repository = repo,
                    currentUserId = uid,
                    authDisplayName = displayName,
                    authEmail = email,
                    authPhotoUrl = photoUrl,
                    isGuest = isGuest
                ) as T
            }
        }
    )

    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val vocabList by viewModel.vocabState.collectAsStateWithLifecycle()
    val isProfileLoaded by viewModel.isProfileLoaded.collectAsStateWithLifecycle()
    val onboardingCompleted by viewModel.onboardingCompleted.collectAsStateWithLifecycle()
    val isOnboardingDone = profile.onboardingDone || onboardingCompleted
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(vocabList) {
        if (vocabList.isNotEmpty()) {
            audioPlayer.repository.indexVocabWords(vocabList)
        }
    }

    LaunchedEffect(profile.audioOfflineOnly) {
        audioPlayer.setOfflineOnly(profile.audioOfflineOnly)
    }

    LaunchedEffect(toastMessage) {
        val msg = toastMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearToast()
    }

    var currentRoute by remember { mutableStateOf<AppRoute?>(null) }
    LaunchedEffect(isProfileLoaded, isOnboardingDone, profile.continueLastPage, profile.startDestination, profile.lastRoute) {
        if (currentRoute == null && isProfileLoaded && isOnboardingDone) {
            currentRoute = if (profile.continueLastPage) profile.lastRoute else profile.startDestination
        }
    }

    val navigate: (AppRoute) -> Unit = { target ->
        currentRoute = target
        viewModel.recordLastRoute(target)
    }

    KotoPathTheme(
        themeMode = profile.themeMode,
        accentHex = profile.accentHex,
        uiLanguage = profile.uiLanguage,
        explanationLanguage = profile.explanationLanguage,
        fontScale = profile.fontScale,
        reducedMotion = profile.reducedMotion,
        readingDisplayMode = profile.readingDisplayMode
    ) {
        if (!isProfileLoaded) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {}
        } else if (!isOnboardingDone) {
            OnboardingScreen(
                initialProfile = profile,
                onComplete = { uiLang, explLang, level, dailyVocab, dailyKanji, theme, accentHex, navPos ->
                    viewModel.completeOnboarding(
                        uiLang = uiLang,
                        explLang = explLang,
                        level = level,
                        dailyVocab = dailyVocab,
                        dailyKanji = dailyKanji,
                        theme = theme,
                        accentHex = accentHex,
                        navPosition = navPos
                    )
                    currentRoute = AppRoute.DASHBOARD
                }
            )
        } else {
            val activeRoute = currentRoute ?: AppRoute.DASHBOARD

            // Return cleanly to Dashboard when pressing back on secondary screens
            BackHandler(enabled = activeRoute != AppRoute.DASHBOARD) {
                navigate(AppRoute.DASHBOARD)
            }

            Box(modifier = Modifier.fillMaxSize()) {
                AdaptiveNavScaffold(
                    navPosition = profile.navPosition,
                    currentRoute = activeRoute,
                    onNavigate = navigate
                ) {
                    when (activeRoute) {
                        AppRoute.DASHBOARD, AppRoute.STATS -> DashboardScreen(
                            viewModel = viewModel,
                            onNavigate = navigate
                        )

                        AppRoute.VOCAB, AppRoute.REVIEW -> VocabularyScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer
                        )

                        AppRoute.KANJI -> KanjiScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer
                        )

                        AppRoute.GRAMMAR -> GrammarScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer
                        )

                        AppRoute.DICTIONARY -> DictionaryScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer,
                            onNavigate = navigate
                        )

                        AppRoute.READING -> ReadingScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer,
                            onBack = { navigate(AppRoute.DASHBOARD) },
                            onOpenDictionary = { navigate(AppRoute.DICTIONARY) }
                        )

                        AppRoute.PRONUNCIATION -> PronunciationStudioScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer,
                            onBack = { navigate(AppRoute.DASHBOARD) }
                        )

                        AppRoute.QUIZ -> QuizScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer,
                            onBack = { navigate(AppRoute.DASHBOARD) },
                            onOpenMockExam = { navigate(AppRoute.MOCK_EXAM) }
                        )

                        AppRoute.TOOLS -> ToolsHubScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer,
                            onBack = { navigate(AppRoute.DASHBOARD) }
                        )

                        AppRoute.MOCK_EXAM -> MockExamScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer,
                            onBack = { navigate(AppRoute.QUIZ) }
                        )

                        AppRoute.SETTINGS -> SettingsScreen(
                            viewModel = viewModel,
                            audioPlayer = audioPlayer,
                            onRequestSignIn = onRequestSignIn,
                            onSignedOut = onSignedOut
                        )
                    }
                }

                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 84.dp)
                )
            }
        }
    }
}
