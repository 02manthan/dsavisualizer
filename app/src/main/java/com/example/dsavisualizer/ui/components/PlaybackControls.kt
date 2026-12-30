package com.example.dsavisualizer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dsavisualizer.ui.theme.InkMuted
import com.example.dsavisualizer.ui.theme.InkPrimary
import java.util.Locale

/**
 * Reusable playback bar for stepping through any algorithm flipbook.
 *
 * This Composable does not own any state itself: it displays the values passed in
 * and reports button taps/slider drags back up via callbacks ("state hoisting").
 */
@Composable
fun PlaybackControls(
    isPlaying: Boolean,
    canStepBack: Boolean,
    canStepForward: Boolean,
    speedMultiplier: Float,
    onPlayPauseClick: () -> Unit,
    onStepBackClick: () -> Unit,
    onStepForwardClick: () -> Unit,
    onResetClick: () -> Unit,
    onSpeedChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Speed control row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Speed",
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted
            )
            Slider(
                value = speedMultiplier,
                onValueChange = onSpeedChange,
                valueRange = 0.5f..3.0f,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = String.format(Locale.US, "%.1fx", speedMultiplier),
                style = MaterialTheme.typography.bodyMedium,
                color = InkPrimary
            )
        }

        // Transport buttons row
        val buttonPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onResetClick,
                enabled = canStepBack,
                contentPadding = buttonPadding,
                modifier = Modifier.weight(1f)
            ) {
                Text("Reset", maxLines = 1)
            }
            OutlinedButton(
                onClick = onStepBackClick,
                enabled = canStepBack,
                contentPadding = buttonPadding,
                modifier = Modifier.weight(1f)
            ) {
                Text("Back", maxLines = 1)
            }
            Button(
                onClick = onPlayPauseClick,
                contentPadding = buttonPadding,
                modifier = Modifier.weight(1.2f)
            ) {
                Text(
                    text = when {
                        isPlaying -> "Pause"
                        !canStepForward && canStepBack -> "Replay"
                        else -> "Play"
                    },
                    maxLines = 1
                )
            }
            OutlinedButton(
                onClick = onStepForwardClick,
                enabled = canStepForward,
                contentPadding = buttonPadding,
                modifier = Modifier.weight(1f)
            ) {
                Text("Next", maxLines = 1)
            }
        }
    }
}
