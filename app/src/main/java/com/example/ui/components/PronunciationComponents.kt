package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.JapaneseAudioPlayer
import com.example.audio.PitchAccentInfo
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalInfoColor

/**
 * Compact one-tap normal + slow audio buttons for examples, dictionary items, and reading lines.
 * Preserves 48.dp minimum touch targets on both buttons.
 */
@Composable
fun CompactAudioPair(
    audioPlayer: JapaneseAudioPlayer,
    text: String,
    activeKey: String? = null,
    isActive: Boolean = false,
    showRepeat: Boolean = false,
    vocabId: String? = null,
    modifier: Modifier = Modifier
) {
    val hasClip = remember(vocabId, text) {
        if (!vocabId.isNullOrBlank()) audioPlayer.hasHumanAudioForVocab(vocabId)
        else audioPlayer.hasHumanAudioForText(text)
    }
    val activeTint by animateColorAsState(
        targetValue = when {
            isActive -> MaterialTheme.colorScheme.primary
            !hasClip -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
            else -> MaterialTheme.colorScheme.onSurfaceVariant
        },
        label = "audioTint"
    )
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = {
                if (isActive) audioPlayer.stop()
                else if (!vocabId.isNullOrBlank()) audioPlayer.playVocab(vocabId, slow = false, repeat = 1, activeKey = activeKey)
                else audioPlayer.play(text = text, slow = false, repeat = 1, activeKey = activeKey)
            },
            modifier = Modifier.testTag("audio_normal_button")
        ) {
            Icon(
                if (isActive) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                contentDescription = if (isActive) "Stop Japanese audio" else if (hasClip) "Play human Japanese audio" else "Audio unavailable",
                tint = if (!hasClip) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f) else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(21.dp)
            )
        }
        IconButton(
            onClick = {
                if (!vocabId.isNullOrBlank()) audioPlayer.playVocab(vocabId, slow = true, repeat = 1, activeKey = activeKey)
                else audioPlayer.speakSlow(text = text, activeKey = activeKey)
            },
            enabled = hasClip,
            modifier = Modifier.testTag("audio_slow_button")
        ) {
            Icon(
                Icons.Rounded.SlowMotionVideo,
                contentDescription = "Play human audio slowly",
                tint = activeTint,
                modifier = Modifier.size(19.dp)
            )
        }
        if (showRepeat) {
            IconButton(
                onClick = {
                    if (!vocabId.isNullOrBlank()) audioPlayer.playVocab(vocabId, slow = false, repeat = 2, activeKey = activeKey)
                    else audioPlayer.play(text = text, slow = false, repeat = 2, activeKey = activeKey)
                },
                enabled = hasClip,
                modifier = Modifier.testTag("audio_repeat_button")
            ) {
                Icon(
                    Icons.Rounded.Repeat,
                    contentDescription = "Repeat human audio twice",
                    tint = activeTint,
                    modifier = Modifier.size(19.dp)
                )
            }
        }
    }
}

/**
 * Full-width accessible audio control bar (Normal / Slow / Repeat 2× / Stop) for flashcards & studio.
 * Plays ONLY verified human-recorded audio; never falls back to synthetic TTS.
 */
@Composable
fun AudioControlBar(
    audioPlayer: JapaneseAudioPlayer,
    text: String,
    activeKey: String? = null,
    isActive: Boolean = false,
    vocabId: String? = null,
    modifier: Modifier = Modifier
) {
    val hasClip = remember(vocabId, text) {
        if (!vocabId.isNullOrBlank()) audioPlayer.hasHumanAudioForVocab(vocabId)
        else audioPlayer.hasHumanAudioForText(text)
    }
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledTonalIconButton(
                onClick = {
                    if (isActive) audioPlayer.stop()
                    else if (!vocabId.isNullOrBlank()) audioPlayer.playVocab(vocabId, slow = false, repeat = 1, activeKey = activeKey)
                    else audioPlayer.play(text = text, slow = false, repeat = 1, activeKey = activeKey)
                },
                colors = IconButtonDefaults.filledTonalIconButtonColors(
                    containerColor = when {
                        !hasClip -> MaterialTheme.colorScheme.surfaceVariant
                        isActive -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.primaryContainer
                    },
                    contentColor = when {
                        !hasClip -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        isActive -> MaterialTheme.colorScheme.onPrimary
                        else -> MaterialTheme.colorScheme.primary
                    }
                ),
                modifier = Modifier.testTag("bar_play_normal")
            ) {
                Icon(
                    if (isActive) Icons.Rounded.Stop else Icons.Rounded.VolumeUp,
                    contentDescription = if (isActive) "Stop playback" else if (hasClip) "Play human recording" else "Audio unavailable"
                )
            }
            FilledTonalIconButton(
                onClick = {
                    if (!vocabId.isNullOrBlank()) audioPlayer.playVocab(vocabId, slow = true, repeat = 1, activeKey = activeKey)
                    else audioPlayer.speakSlow(text = text, activeKey = activeKey)
                },
                enabled = hasClip,
                modifier = Modifier.testTag("bar_play_slow")
            ) {
                Icon(Icons.Rounded.SlowMotionVideo, contentDescription = "Play slowly")
            }
            FilledTonalIconButton(
                onClick = {
                    if (!vocabId.isNullOrBlank()) audioPlayer.playVocab(vocabId, slow = false, repeat = 2, activeKey = activeKey)
                    else audioPlayer.play(text = text, slow = false, repeat = 2, activeKey = activeKey)
                },
                enabled = hasClip,
                modifier = Modifier.testTag("bar_play_repeat")
            ) {
                Icon(Icons.Rounded.Repeat, contentDescription = "Repeat twice")
            }
        }
        if (!hasClip) {
            Text(
                "Audio unavailable",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            )
        }
    }
}

/**
 * Visual Tokyo Standard pitch-accent contour diagram rendered on Compose Canvas.
 * Displays each mora labeled beneath a crisp High/Low step curve plus the particle indicator.
 */
@Composable
fun PitchAccentChart(
    info: PitchAccentInfo,
    modifier: Modifier = Modifier
) {
    val lineColor = MaterialTheme.colorScheme.primary
    val dropColor = Color(0xFFD32F2F)
    val guideColor = MaterialTheme.colorScheme.outlineVariant
    val particleColor = LocalInfoColor.current

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(14.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "[${info.downstep}] ${info.patternType.label}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = info.patternType.jpLabel,
                        fontFamily = JapaneseFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "Tokyo pitch",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.height(8.dp))

            val totalSlots = info.morae.size + 1 // +1 for following particle placeholder (が)
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp)
            ) {
                val highY = size.height * 0.24f
                val lowY = size.height * 0.78f
                val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)
                drawLine(guideColor, Offset(0f, highY), Offset(size.width, highY), strokeWidth = 1.5f, pathEffect = dash)
                drawLine(guideColor, Offset(0f, lowY), Offset(size.width, lowY), strokeWidth = 1.5f, pathEffect = dash)

                val slotW = size.width / totalSlots.coerceAtLeast(1)
                val points = mutableListOf<Offset>()
                info.highPattern.forEachIndexed { idx, isHigh ->
                    val x = idx * slotW + slotW / 2f
                    points.add(Offset(x, if (isHigh) highY else lowY))
                }
                val particleHigh = when {
                    info.downstep == 0 -> info.morae.size > 1 || info.highPattern.lastOrNull() == true || !info.particleDrops
                    else -> false
                }
                val particlePt = Offset((totalSlots - 1) * slotW + slotW / 2f, if (particleHigh) highY else lowY)
                points.add(particlePt)

                if (points.size >= 2) {
                    val path = Path().apply {
                        moveTo(points.first().x, points.first().y)
                        points.drop(1).forEach { lineTo(it.x, it.y) }
                    }
                    drawPath(
                        path = path,
                        color = lineColor,
                        style = Stroke(width = 4.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }

                // Draw dots on each mora; highlight downstep drop mora
                info.highPattern.forEachIndexed { idx, isHigh ->
                    val isDropMora = info.downstep > 0 && idx == info.downstep - 1
                    val pt = points[idx]
                    drawCircle(
                        color = if (isDropMora) dropColor else lineColor,
                        radius = if (isDropMora) 7f else 5.5f,
                        center = pt
                    )
                    if (!isHigh && isDropMora) {
                        drawCircle(Color.White, radius = 2.5f, center = pt)
                    }
                }
                // Hollow ring for following particle
                drawCircle(color = particleColor, radius = 5.5f, center = particlePt, style = Stroke(width = 3f))
            }

            Spacer(Modifier.height(2.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                info.morae.forEachIndexed { idx, mora ->
                    val isDrop = info.downstep > 0 && idx == info.downstep - 1
                    Text(
                        text = mora,
                        fontFamily = JapaneseFontFamily,
                        fontSize = 13.sp,
                        fontWeight = if (isDrop) FontWeight.Bold else FontWeight.Medium,
                        color = if (isDrop) dropColor else MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f)
                    )
                }
                Text(
                    text = "が",
                    fontFamily = JapaneseFontFamily,
                    fontSize = 12.sp,
                    color = particleColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
