package com.flightfinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import kotlin.math.atan2

private val SkyBlue = Color(0xFF38A9E8)
private val DarkBlue = Color(0xFF168ACB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                FlightFinderScreen()
            }
        }
    }
}

@Composable
fun FlightFinderScreen() {

    val titleScale = remember { Animatable(0.15f) }
    val taglineOffset = remember { Animatable(180f) }
    val flightProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        titleScale.animateTo(
            1.18f,
            animationSpec = tween(1000)
        )
        titleScale.animateTo(
            1f,
            animationSpec = tween(500)
        )

        taglineOffset.animateTo(
            0f,
            animationSpec = tween(1100)
        )

        flightProgress.animateTo(
            1f,
            animationSpec = tween(4500)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "FLIGHT FINDER",
                color = DarkBlue,
                fontSize = 29.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp,
                modifier = Modifier.scale(titleScale.value)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "YOUR JOURNEY STARTS HERE",
                color = SkyBlue,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.sp,
                modifier = Modifier.offset(
                    x = taglineOffset.value.dp
                )
            )
        }

        FlightAnimation(
            progress = flightProgress.value,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun FlightAnimation(
    progress: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {

        val w = size.width
        val h = size.height

        // Heart-free curved flight loop
        val flightPath = Path().apply {
            moveTo(w * 0.50f, h * 0.43f)

            cubicTo(
                w * 0.50f, h * 0.16f,
                w * 0.86f, h * 0.12f,
                w * 0.88f, h * 0.40f
            )

            cubicTo(
                w * 0.91f, h * 0.70f,
                w * 0.72f, h * 0.83f,
                w * 0.50f, h * 0.83f
            )

            cubicTo(
                w * 0.25f, h * 0.83f,
                w * 0.10f, h * 0.67f,
                w * 0.12f, h * 0.40f
            )

            cubicTo(
                w * 0.15f, h * 0.13f,
                w * 0.50f, h * 0.16f,
                w * 0.50f, h * 0.43f
            )
        }

        // Dotted sky-blue flight trail
        drawPath(
            path = flightPath,
            color = SkyBlue.copy(alpha = 0.8f),
            style = androidx.compose.ui.graphics.drawscope.Stroke(
                width = 2.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(
                    floatArrayOf(5.dp.toPx(), 7.dp.toPx())
                )
            )
        )

        // Four curved sections for airplane movement
        val segments = listOf(
            arrayOf(
                Offset(w * 0.50f, h * 0.43f),
                Offset(w * 0.50f, h * 0.16f),
                Offset(w * 0.86f, h * 0.12f),
                Offset(w * 0.88f, h * 0.40f)
            ),
            arrayOf(
                Offset(w * 0.88f, h * 0.40f),
                Offset(w * 0.91f, h * 0.70f),
                Offset(w * 0.72f, h * 0.83f),
                Offset(w * 0.50f, h * 0.83f)
            ),
            arrayOf(
                Offset(w * 0.50f, h * 0.83f),
                Offset(w * 0.25f, h * 0.83f),
                Offset(w * 0.10f, h * 0.67f),
                Offset(w * 0.12f, h * 0.40f)
            ),
            arrayOf(
                Offset(w * 0.12f, h * 0.40f),
                Offset(w * 0.15f, h * 0.13f),
                Offset(w * 0.50f, h * 0.16f),
                Offset(w * 0.50f, h * 0.43f)
            )
        )

        val scaled = (progress.coerceIn(0f, 1f) * 4f)
        val segmentIndex = scaled.toInt().coerceIn(0, 3)
        val t = if (progress >= 1f) {
            1f
        } else {
            scaled - segmentIndex
        }

        val p = segments[segmentIndex]

        fun bezier(a: Offset, b: Offset, c: Offset, d: Offset, t: Float): Offset {
            val u = 1f - t
            return Offset(
                u*u*u*a.x + 3*u*u*t*b.x +
                    3*u*t*t*c.x + t*t*t*d.x,
                u*u*u*a.y + 3*u*u*t*b.y +
                    3*u*t*t*c.y + t*t*t*d.y
            )
        }

        val position = bezier(p[0], p[1], p[2], p[3], t)
        val nextPosition = bezier(
            p[0], p[1], p[2], p[3],
            (t + 0.01f).coerceAtMost(1f)
        )

        val angle = Math.toDegrees(
            atan2(
                (nextPosition.y - position.y).toDouble(),
                (nextPosition.x - position.x).toDouble()
            )
        ).toFloat() + 90f

        // Small airplane
        rotate(
            degrees = angle,
            pivot = position
        ) {
            val s = 12.dp.toPx()

            drawLine(
                color = SkyBlue,
                start = Offset(position.x, position.y - s),
                end = Offset(position.x, position.y + s),
                strokeWidth = 3.dp.toPx()
            )

            drawLine(
                color = SkyBlue,
                start = Offset(position.x - s, position.y + s * 0.25f),
                end = Offset(position.x + s, position.y + s * 0.25f),
                strokeWidth = 3.dp.toPx()
            )

            drawLine(
                color = SkyBlue,
                start = Offset(position.x - s * 0.4f, position.y + s),
                end = Offset(position.x + s * 0.4f, position.y + s),
                strokeWidth = 3.dp.toPx()
            )
        }
    }
}