package com.flightfinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BackgroundColor = Color(0xFFFAFAFA)
private val CardColor = Color.White
private val LogoBlue = Color(0xFF198FD0)
private val SubtitleGray = Color(0xFF687990)
private val HeadingNavy = Color(0xFF172D53)
private val DividerBlue = Color(0xFFE3EDF5)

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
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor),
        contentAlignment = Alignment.Center
    ) {
        val landscape = maxWidth > maxHeight

        val titleSize = if (landscape) 52.sp else 34.sp
        val subtitleSize = if (landscape) 20.sp else 14.sp
        val headingSize = if (landscape) 32.sp else 24.sp
        val footerSize = if (landscape) 22.sp else 18.sp
        val logoSize = if (landscape) 68.dp else 58.dp

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = if (landscape) 28.dp else 16.dp,
                    vertical = if (landscape) 12.dp else 20.dp
                ),
            shape = RoundedCornerShape(42.dp),
            color = CardColor
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = if (landscape) 28.dp else 20.dp,
                        vertical = if (landscape) 30.dp else 28.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {

                AirplaneLogo(
                    modifier = Modifier.size(logoSize)
                )

                Text(
                    text = "FLIGHT FINDER",
                    color = LogoBlue,
                    fontSize = titleSize,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )

                Text(
                    text = "YOUR JOURNEY STARTS HERE",
                    color = SubtitleGray,
                    fontSize = subtitleSize,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(2.dp)
                        .background(DividerBlue)
                )

                Text(
                    text = "Where would you like to go?",
                    color = HeadingNavy,
                    fontSize = headingSize,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Search • Compare • Fly",
                    color = SubtitleGray,
                    fontSize = footerSize,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun AirplaneLogo(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val airplanePath = Path().apply {
            moveTo(12f, 28f)
            lineTo(40f, 39f)
            lineTo(69f, 10f)
            cubicTo(75f, 4f, 84f, 5f, 80f, 17f)
            lineTo(59f, 44f)
            lineTo(67f, 68f)
            cubicTo(69f, 76f, 62f, 81f, 56f, 73f)
            lineTo(42f, 55f)
            lineTo(30f, 68f)
            lineTo(27f, 82f)
            lineTo(20f, 74f)
            lineTo(22f, 61f)
            lineTo(11f, 53f)
            lineTo(25f, 50f)
            lineTo(36f, 40f)
            close()
        }

        scale(
            scaleX = size.width / 100f,
            scaleY = size.height / 100f,
            pivot = Offset.Zero
        ) {
            drawPath(
                path = airplanePath,
                color = LogoBlue,
                style = Stroke(
                    width = 7f,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }
    }
}