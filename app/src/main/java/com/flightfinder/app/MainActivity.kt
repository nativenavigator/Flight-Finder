package com.flightfinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF198FD0)
private val Navy = Color(0xFF172D53)
private val Gray = Color(0xFF687990)
private val LightBackground = Color(0xFFFAFAFA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                FlightFinderApp()
            }
        }
    }
}

@Composable
fun FlightFinderApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = LightBackground,
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Text("✈", fontSize = 23.sp) },
                    label = { Text("Flights") }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Text("🌍", fontSize = 23.sp) },
                    label = { Text("Explore Anywhere") }
                )
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> FlightsPage()
                1 -> ExplorePage()
            }
        }
    }
}

@Composable
fun AppHeader() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.flight_logo),
            contentDescription = "Flight Finder Logo",
            modifier = Modifier.size(54.dp)
        )

        Text(
            text = "FLIGHT FINDER",
            color = Blue,
            fontSize = 29.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = "YOUR JOURNEY STARTS HERE",
            color = Gray,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun FlightsPage() {
    var from by remember { mutableStateOf("") }
    var to by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppHeader()

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "Where would you like to go?",
            color = Navy,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(22.dp))

        OutlinedTextField(
            value = from,
            onValueChange = { from = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("From") },
            placeholder = { Text("Departure city or airport") },
            shape = RoundedCornerShape(14.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = to,
            onValueChange = { to = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("To") },
            placeholder = { Text("Destination city or airport") },
            shape = RoundedCornerShape(14.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(22.dp))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Blue
            )
        ) {
            Text(
                text = "Search Flights",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Search • Compare • Fly",
            color = Gray,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun ExplorePage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppHeader()

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "Explore Anywhere",
            color = Navy,
            fontSize = 25.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Discover your next destination.",
            color = Gray,
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        ExploreDestination("🌴", "Tropical Getaways")
        ExploreDestination("🏔️", "Mountain Escapes")
        ExploreDestination("🏙️", "Amazing Cities")
        ExploreDestination("🏖️", "Beach Destinations")
    }
}

@Composable
fun ExploreDestination(
    emoji: String,
    title: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 30.sp)

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                color = Navy,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
