package com.example.dsavisualizer.ui.canvas

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dsavisualizer.model.SortStep
import com.example.dsavisualizer.ui.theme.BarComparing
import com.example.dsavisualizer.ui.theme.BarDefault
import com.example.dsavisualizer.ui.theme.BarSorted
import com.example.dsavisualizer.ui.theme.BarSwapping
import com.example.dsavisualizer.ui.theme.InkPrimary
import com.example.dsavisualizer.ui.theme.NotebookMarginLine
import com.example.dsavisualizer.ui.theme.NotebookPaper
import com.example.dsavisualizer.ui.theme.NotebookRuleLine
import androidx.compose.ui.text.rememberTextMeasurer

/**
 * Draws a single [SortStep] as vertical bars on a ruled notebook page.
 *
 * Notice this Composable has zero sorting logic: it only reads [step] and
 * animates bar heights and highlight colors smoothly between steps.
 */
@Composable
fun NotebookArrayCanvas(
    step: SortStep,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val maxValue = (step.array.maxOrNull() ?: 1).coerceAtLeast(1)

    // Create smooth height & color animations in @Composable scope (not inside Canvas DrawScope).
    // key(step.array.size) keeps animation slots aligned if the user later tries a different list size.
    val animatedBars = key(step.array.size) {
        step.array.mapIndexed { index, value ->
            val targetFraction = value.coerceAtLeast(0).toFloat() / maxValue.toFloat()
            val heightFraction = animateFloatAsState(
                targetValue = targetFraction,
                animationSpec = tween(durationMillis = 220),
                label = "barHeight_$index"
            )

            val isCompared = step.comparingIndices?.let {
                index == it.first || index == it.second
            } == true

            val targetColor = when {
                isCompared && step.swapped -> BarSwapping
                isCompared -> BarComparing
                index in step.sortedIndices -> BarSorted
                else -> BarDefault
            }
            val barColor = animateColorAsState(
                targetValue = targetColor,
                animationSpec = tween(durationMillis = 200),
                label = "barColor_$index"
            )

            Triple(value, heightFraction, barColor)
        }
    }

    val shape = RoundedCornerShape(12.dp)

    Canvas(
        modifier = modifier
            .clip(shape)
            .border(width = 1.dp, color = NotebookRuleLine, shape = shape)
    ) {
        // 1. Notebook paper background
        drawRect(color = NotebookPaper)

        // 2. Horizontal ruled lines
        val ruleSpacing = 28.dp.toPx()
        var lineY = ruleSpacing
        while (lineY < size.height) {
            drawLine(
                color = NotebookRuleLine,
                start = Offset(0f, lineY),
                end = Offset(size.width, lineY),
                strokeWidth = 1.dp.toPx()
            )
            lineY += ruleSpacing
        }

        // 3. Vertical red notebook margin line
        val marginX = 28.dp.toPx()
        drawLine(
            color = NotebookMarginLine,
            start = Offset(marginX, 0f),
            end = Offset(marginX, size.height),
            strokeWidth = 1.5.dp.toPx()
        )

        if (animatedBars.isEmpty()) return@Canvas

        // 4. Compute bar layout to the right of the red margin line
        val leftPad = marginX + 16.dp.toPx()
        val rightPad = 16.dp.toPx()
        val topPad = 36.dp.toPx()
        val bottomPad = 20.dp.toPx()

        val usableWidth = (size.width - leftPad - rightPad).coerceAtLeast(1f)
        val maxBarHeight = (size.height - topPad - bottomPad).coerceAtLeast(1f)
        val baselineY = size.height - bottomPad

        val count = animatedBars.size
        val slotWidth = usableWidth / count
        val barWidth = (slotWidth * 0.65f).coerceAtLeast(8.dp.toPx())
        val gap = (slotWidth - barWidth) / 2f
        val corner = CornerRadius(6.dp.toPx(), 6.dp.toPx())

        animatedBars.forEachIndexed { index, (value, heightState, colorState) ->
            // Minimum visible height so even a 0 value draws a small stub
            val barHeight = (maxBarHeight * heightState.value).coerceAtLeast(6.dp.toPx())
            val barLeft = leftPad + index * slotWidth + gap

            // Remember: in Canvas, y = 0 is the TOP, so the bar's top edge is baselineY - barHeight
            val barTop = baselineY - barHeight

            drawRoundRect(
                color = colorState.value,
                topLeft = Offset(x = barLeft, y = barTop),
                size = Size(width = barWidth, height = barHeight),
                cornerRadius = corner
            )

            // Draw the number label centered above the bar
            val measured = textMeasurer.measure(
                text = value.toString(),
                style = TextStyle(
                    color = InkPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
            val textX = barLeft + (barWidth - measured.size.width) / 2f
            val textY = (barTop - measured.size.height - 6.dp.toPx()).coerceAtLeast(4.dp.toPx())

            drawText(
                textLayoutResult = measured,
                topLeft = Offset(x = textX, y = textY)
            )
        }
    }
}
