package com.andreaserick.multiversechess.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.sqrt

/** One turn of the glass: the sand runs through, then the glass flips. */
private const val CYCLE_MILLIS = 2200

/** The share of a cycle the sand spends running; the rest is the flip. */
private const val RUNNING = 0.8f

/**
 * Time passing, for waits: an hourglass whose sand runs down and which then turns over, like the
 * app's icon. Used wherever the game waits on a thought (the computer's, an AI's, a friend's),
 * instead of the stock spinner, which says nothing about a game of time.
 *
 * Drawn entirely in the draw phase, so the running sand never recomposes; with animations off it
 * stands still, half run through.
 */
@Composable
fun Hourglass(modifier: Modifier = Modifier, size: Dp = 16.dp, color: Color = Palette.accent) {
    val reduced = LocalReducedMotion.current
    val phase: State<Float> = if (reduced) {
        remember { mutableFloatStateOf(RUNNING / 2) }
    } else {
        rememberInfiniteTransition(label = "hourglass").animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(CYCLE_MILLIS, easing = LinearEasing)),
            label = "sand",
        )
    }
    Canvas(
        modifier
            .size(size)
            .semantics { progressBarRangeInfo = ProgressBarRangeInfo.Indeterminate },
    ) {
        val t = phase.value
        val run = (t / RUNNING).coerceIn(0f, 1f)
        val turn = if (t <= RUNNING) 0f else FastOutSlowInEasing.transform((t - RUNNING) / (1 - RUNNING))
        rotate(180f * turn) { drawGlass(run, color) }
    }
}

/** The glass with [run] of its sand fallen (0 all above, 1 all below). */
private fun DrawScope.drawGlass(run: Float, color: Color) {
    val h = size.height
    val stroke = (h * 0.085f).coerceAtLeast(1f)
    val cx = size.width / 2
    val half = h * 0.34f // half the width of the glass at its widest
    val top = h * 0.1f
    val bottom = h * 0.9f
    val mid = h / 2
    val bulb = mid - top // height of each bulb
    val inset = stroke * 0.9f // sand sits inside the glass's line

    fun widthAt(depth: Float) = (half - inset) * (depth / bulb).coerceIn(0f, 1f)

    // Sand above: a cone on the neck, its area shrinking with what has fallen.
    val above = 1 - run
    if (above > 0.01f) {
        val s = (bulb - inset) * sqrt(above)
        drawPath(
            Path().apply {
                moveTo(cx, mid)
                lineTo(cx - widthAt(s), mid - s)
                lineTo(cx + widthAt(s), mid - s)
                close()
            },
            color.copy(alpha = 0.85f),
        )
    }
    // Sand below: the bulb filled from the floor, leaving an empty cone under the neck.
    if (run > 0.01f) {
        val floor = bottom - inset
        val e = (floor - mid) * sqrt(1 - run)
        drawPath(
            Path().apply {
                moveTo(cx - widthAt(e), mid + e)
                lineTo(cx + widthAt(e), mid + e)
                lineTo(cx + widthAt(floor - mid), floor)
                lineTo(cx - widthAt(floor - mid), floor)
                close()
            },
            color.copy(alpha = 0.85f),
        )
        // The thread of sand falling while it runs.
        if (run < 0.99f) {
            drawLine(color, Offset(cx, mid), Offset(cx, mid + e), strokeWidth = stroke * 0.6f, cap = StrokeCap.Round)
        }
    }
    // The glass and its two caps.
    drawPath(
        Path().apply {
            moveTo(cx - half, top)
            lineTo(cx + half, top)
            lineTo(cx, mid)
            lineTo(cx + half, bottom)
            lineTo(cx - half, bottom)
            lineTo(cx, mid)
            close()
        },
        color,
        style = Stroke(stroke, join = StrokeJoin.Round),
    )
    val cap = half + stroke
    drawLine(color, Offset(cx - cap, top), Offset(cx + cap, top), strokeWidth = stroke * 1.4f, cap = StrokeCap.Round)
    drawLine(color, Offset(cx - cap, bottom), Offset(cx + cap, bottom), strokeWidth = stroke * 1.4f, cap = StrokeCap.Round)
}
