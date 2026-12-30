package com.example.dsavisualizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dsavisualizer.algorithm.bubbleSortWithSteps
import com.example.dsavisualizer.ui.canvas.NotebookArrayCanvas
import com.example.dsavisualizer.ui.components.PlaybackControls
import com.example.dsavisualizer.ui.theme.BarComparing
import com.example.dsavisualizer.ui.theme.BarSorted
import com.example.dsavisualizer.ui.theme.BarSwapping
import com.example.dsavisualizer.ui.theme.DSAVisualizerTheme
import com.example.dsavisualizer.ui.theme.InkMuted
import com.example.dsavisualizer.ui.theme.InkPrimary
import com.example.dsavisualizer.ui.theme.NotebookPaper
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DSAVisualizerTheme(darkTheme = false, dynamicColor = false) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = NotebookPaper
                ) { innerPadding ->
                    BubbleSortNotebookScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BubbleSortNotebookScreen(modifier: Modifier = Modifier) {
    // Generate the flipbook once and remember it across UI redraws
    val steps = remember {
        bubbleSortWithSteps(listOf(38, 12, 54, 21, 9, 45))
    }

    // Tracks which flipbook page we are currently looking at, plus auto-play state
    var stepIndex by remember { mutableIntStateOf(0) }
    var isPlaying by remember { mutableStateOf(false) }
    var speedMultiplier by remember { mutableFloatStateOf(1f) }
    val currentStep = steps[stepIndex]

    // Auto-advance through the flipbook whenever isPlaying is true.
    // Whenever isPlaying or speedMultiplier changes, Compose cancels and restarts this loop cleanly.
    LaunchedEffect(isPlaying, speedMultiplier, steps) {
        while (isPlaying && stepIndex < steps.lastIndex) {
            val delayMs = (600L / speedMultiplier).toLong()
            delay(delayMs)
            stepIndex++
        }
        if (stepIndex >= steps.lastIndex) {
            isPlaying = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header row: algorithm title + current page counter
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Bubble Sort",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = InkPrimary
            )
            Text(
                text = "Step ${stepIndex + 1} / ${steps.size}",
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted
            )
        }

        // Color legend
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LegendItem(color = BarComparing, label = "Compare")
            LegendItem(color = BarSwapping, label = "Swap")
            LegendItem(color = BarSorted, label = "Sorted")
        }

        // Notebook page with bars
        NotebookArrayCanvas(
            step = currentStep,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )

        // Caption describing the current step
        Text(
            text = currentStep.description,
            style = MaterialTheme.typography.titleMedium,
            color = InkPrimary
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Playback controls: speed slider + Reset / Back / Play-Pause / Next
        PlaybackControls(
            isPlaying = isPlaying,
            canStepBack = stepIndex > 0,
            canStepForward = stepIndex < steps.lastIndex,
            speedMultiplier = speedMultiplier,
            onPlayPauseClick = {
                if (isPlaying) {
                    isPlaying = false
                } else {
                    if (stepIndex >= steps.lastIndex) {
                        stepIndex = 0
                    }
                    isPlaying = true
                }
            },
            onStepBackClick = {
                isPlaying = false
                if (stepIndex > 0) stepIndex--
            },
            onStepForwardClick = {
                isPlaying = false
                if (stepIndex < steps.lastIndex) stepIndex++
            },
            onResetClick = {
                isPlaying = false
                stepIndex = 0
            },
            onSpeedChange = { speedMultiplier = it }
        )
    }
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color = color, shape = CircleShape)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = InkMuted
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BubbleSortNotebookPreview() {
    DSAVisualizerTheme(darkTheme = false, dynamicColor = false) {
        BubbleSortNotebookScreen()
    }
}
