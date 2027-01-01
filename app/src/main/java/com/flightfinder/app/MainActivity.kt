package com.flightfinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BackgroundColor = Color(0xFFFAFAFA)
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

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = if (landscape) 28.dp else 16.dp,
                    vertical = if (landscape) 12.dp else 20.dp
                ),
            shape = RoundedCornerShape(42.dp),
            color = Color.White
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = 20.dp,
                        vertical = if (landscape) 20.dp else 28.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {

                Image(
                    painter = painterResource(
                        id = R.drawable.flight_logo
                    ),
                    contentDescription = "Flight Finder Airplane Logo",
                    modifier = Modifier.size(
                        if (landscape) 68.dp else 58.dp
                    ),
                    contentScale = ContentScale.Fit
                )

                Text(
                    text = "FLIGHT FINDER",
                    color = LogoBlue,
                    fontSize = if (landscape) 52.sp else 34.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )

                Text(
                    text = "YOUR JOURNEY STARTS HERE",
                    color = SubtitleGray,
                    fontSize = if (landscape) 20.sp else 14.sp,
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
                    fontSize = if (landscape) 32.sp else 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Search • Compare • Fly",
                    color = SubtitleGray,
                    fontSize = if (landscape) 22.sp else 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
