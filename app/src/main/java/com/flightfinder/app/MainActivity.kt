package com.flightfinder.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Blue = Color(0xFF198FD0)
private val Navy = Color(0xFF172D53)
private val Gray = Color(0xFF687990)
private val PageBackground = Color(0xFFFAFAFA)

enum class TripType {
    ONE_WAY, ROUND_TRIP, MULTI_CITY
}

class FlightLeg {
    var from by mutableStateOf("")
    var to by mutableStateOf("")
    var date by mutableStateOf<Long?>(null)
}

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
    var showIntro by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(3000)
        showIntro = false
    }

    if (showIntro) {
        IntroPage()
    } else {
        MainFlightApp()
    }
}

@Composable
fun IntroPage() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            shadowElevation = 3.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 42.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.flight_logo),
                    contentDescription = "Flight Finder Airplane Logo",
                    modifier = Modifier.size(90.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    "FLIGHT FINDER",
                    color = Blue,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    "YOUR JOURNEY STARTS HERE",
                    color = Gray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(28.dp))

                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(0.75f),
                    color = Color(0xFFDCECF6),
                    thickness = 1.dp
                )

                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    "Where would you like to go?",
                    color = Navy,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(9.dp))

                Text(
                    "Search • Compare • Fly",
                    color = Gray,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun MainFlightApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = PageBackground,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Text("✈", fontSize = 22.sp) },
                    label = { Text("Flights") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Text("🌍", fontSize = 22.sp) },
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
            if (selectedTab == 0) FlightsPage() else ExplorePage()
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
            modifier = Modifier.size(48.dp)
        )
        Text(
            "FLIGHT FINDER",
            color = Blue,
            fontSize = 27.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            "YOUR JOURNEY STARTS HERE",
            color = Gray,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun FlightsPage() {
    val context = LocalContext.current

    var tripType by remember { mutableStateOf(TripType.ONE_WAY) }
    var from by remember { mutableStateOf("") }
    var to by remember { mutableStateOf("") }
    var departureDate by remember { mutableStateOf<Long?>(null) }
    var returnDate by remember { mutableStateOf<Long?>(null) }

    var showDeparturePicker by remember { mutableStateOf(false) }
    var showReturnPicker by remember { mutableStateOf(false) }
    var showPassengerDialog by remember { mutableStateOf(false) }

    var adults by remember { mutableIntStateOf(1) }
    var children by remember { mutableIntStateOf(0) }
    var infants by remember { mutableIntStateOf(0) }
    var cabinClass by remember { mutableStateOf("Economy") }
    var directFlightsOnly by remember { mutableStateOf(false) }

    val multiCityLegs = remember {
        mutableStateListOf(FlightLeg(), FlightLeg())
    }

    val dateFormat = remember {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    }

    fun dateText(value: Long?): String {
        return value?.let { dateFormat.format(Date(it)) } ?: "Select date"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppHeader()
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Find your next flight",
            color = Navy,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            TripTypeButton(
                "One-way",
                tripType == TripType.ONE_WAY,
                Modifier.weight(1f)
            ) { tripType = TripType.ONE_WAY }

            TripTypeButton(
                "Round-trip",
                tripType == TripType.ROUND_TRIP,
                Modifier.weight(1f)
            ) { tripType = TripType.ROUND_TRIP }

            TripTypeButton(
                "Multi-city",
                tripType == TripType.MULTI_CITY,
                Modifier.weight(1f)
            ) { tripType = TripType.MULTI_CITY }
        }

        Spacer(modifier = Modifier.height(18.dp))

        if (tripType != TripType.MULTI_CITY) {
            AirportField("FROM", from, "Departure city or airport") {
                from = it
            }
            Spacer(modifier = Modifier.height(10.dp))
            AirportField("TO", to, "Destination city or airport") {
                to = it
            }
        } else {
            Text(
                "Your flight routes",
                color = Navy,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            multiCityLegs.forEachIndexed { index, leg ->
                MultiCityRoute(index + 1, leg, dateFormat)
            }

            if (multiCityLegs.size < 6) {
                TextButton(
                    onClick = { multiCityLegs.add(FlightLeg()) },
                    modifier = Modifier.align(Alignment.Start)
                ) {
                    Text("+ Add another city", color = Blue)
                }
            }

            if (multiCityLegs.size > 2) {
                TextButton(
                    onClick = {
                        multiCityLegs.removeAt(multiCityLegs.lastIndex)
                    },
                    modifier = Modifier.align(Alignment.Start)
                ) {
                    Text("Remove last route", color = Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (tripType != TripType.MULTI_CITY) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DateField(
                    "DEPARTURE",
                    dateText(departureDate),
                    Modifier.weight(1f)
                ) {
                    showDeparturePicker = true
                }

                if (tripType == TripType.ROUND_TRIP) {
                    DateField(
                        "RETURN",
                        dateText(returnDate),
                        Modifier.weight(1f)
                    ) {
                        showReturnPicker = true
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            shadowElevation = 1.dp,
            onClick = { showPassengerDialog = true }
        ) {
            Column(modifier = Modifier.padding(15.dp)) {
                Text(
                    "PASSENGERS & CABIN CLASS",
                    color = Gray,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "$adults Adults · $children Children · $infants Infants",
                    color = Navy,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(cabinClass, color = Gray, fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            shadowElevation = 1.dp
        ) {
            Row(
                modifier = Modifier.padding(15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Direct flights only",
                        color = Navy,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Show non-stop flights only",
                        color = Gray,
                        fontSize = 12.sp
                    )
                }
                Switch(
                    checked = directFlightsOnly,
                    onCheckedChange = { directFlightsOnly = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = Blue
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val valid = if (tripType == TripType.MULTI_CITY) {
                    multiCityLegs.all {
                        it.from.isNotBlank() && it.to.isNotBlank()
                    }
                } else {
                    from.isNotBlank() && to.isNotBlank()
                }

                val datesValid = when (tripType) {
                    TripType.ONE_WAY ->
                        departureDate != null

                    TripType.ROUND_TRIP ->
                        departureDate != null &&
                            returnDate != null &&
                            returnDate!! >= departureDate!!

                    TripType.MULTI_CITY ->
                        multiCityLegs.all { it.date != null }
                }

                if (!valid) {
                    Toast.makeText(
                        context,
                        "Please enter departure and destination",
                        Toast.LENGTH_LONG
                    ).show()
                } else if (!datesValid) {
                    Toast.makeText(
                        context,
                        "Please select valid travel dates",
                        Toast.LENGTH_LONG
                    ).show()
                } else if (infants > adults) {
                    Toast.makeText(
                        context,
                        "Infants cannot exceed adults",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    Toast.makeText(
                        context,
                        "Search form ready. Flight search API is not connected yet.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) {
            Text(
                "Search Flights",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(18.dp))
        Text(
            "Search • Compare • Fly",
            color = Gray,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(12.dp))
    }

    if (showDeparturePicker) {
        FlightDatePicker(
            departureDate,
            onDismiss = { showDeparturePicker = false }
        ) {
            departureDate = it
            if (returnDate != null && returnDate!! < it) returnDate = null
            showDeparturePicker = false
        }
    }

    if (showReturnPicker) {
        FlightDatePicker(
            returnDate,
            onDismiss = { showReturnPicker = false }
        ) {
            returnDate = it
            showReturnPicker = false
        }
    }

    if (showPassengerDialog) {
        PassengerDialog(
            adults,
            children,
            infants,
            cabinClass,
            { adults = it },
            { children = it },
            { infants = it },
            { cabinClass = it },
            { showPassengerDialog = false }
        )
    }
}

@Composable
fun TripTypeButton(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(45.dp),
        contentPadding = PaddingValues(horizontal = 3.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) Blue else Color(0xFFEAF2F8),
            contentColor = if (selected) Color.White else Navy
        )
    ) {
        Text(text, fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1)
    }
}

@Composable
fun AirportField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        singleLine = true,
        shape = RoundedCornerShape(13.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Blue,
            focusedLabelColor = Blue
        )
    )
}

@Composable
fun DateField(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.height(75.dp),
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        shadowElevation = 1.dp,
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                label,
                color = Gray,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                value,
                color = Navy,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun MultiCityRoute(
    number: Int,
    leg: FlightLeg,
    dateFormat: SimpleDateFormat
) {
    var showDatePicker by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp)
            .background(Color.White, RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Text(
            "FLIGHT $number",
            color = Blue,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = leg.from,
            onValueChange = { leg.from = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("From") },
            singleLine = true,
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(modifier = Modifier.height(7.dp))

        OutlinedTextField(
            value = leg.to,
            onValueChange = { leg.to = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("To") },
            singleLine = true,
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        DateField(
            "DEPARTURE DATE",
            leg.date?.let { dateFormat.format(Date(it)) } ?: "Select date",
            Modifier.fillMaxWidth()
        ) {
            showDatePicker = true
        }
    }

    if (showDatePicker) {
        FlightDatePicker(
            leg.date,
            onDismiss = { showDatePicker = false }
        ) {
            leg.date = it
            showDatePicker = false
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightDatePicker(
    initialDate: Long?,
    onDismiss: () -> Unit,
    onDateSelected: (Long) -> Unit
) {
    val dateState = rememberDatePickerState(
        initialSelectedDateMillis = initialDate
    )

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    dateState.selectedDateMillis?.let {
                        onDateSelected(it)
                    }
                }
            ) {
                Text("OK", color = Blue)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    ) {
        DatePicker(state = dateState, showModeToggle = true)
    }
}

@Composable
fun PassengerDialog(
    adults: Int,
    children: Int,
    infants: Int,
    cabinClass: String,
    onAdultsChange: (Int) -> Unit,
    onChildrenChange: (Int) -> Unit,
    onInfantsChange: (Int) -> Unit,
    onCabinChange: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "Passengers & Cabin Class",
                color = Navy,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                PassengerCounter("Adults", adults, 1, 9, onAdultsChange)
                PassengerCounter("Children", children, 0, 8, onChildrenChange)
                PassengerCounter("Infants", infants, 0, 8, onInfantsChange)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "Cabin Class",
                    color = Navy,
                    fontWeight = FontWeight.Bold
                )

                Box {
                    OutlinedButton(
                        onClick = { expanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(cabinClass)
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        listOf(
                            "Economy",
                            "Premium Economy",
                            "Business",
                            "First Class"
                        ).forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    onCabinChange(option)
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Done", color = Blue)
            }
        }
    )
}

@Composable
fun PassengerCounter(
    label: String,
    count: Int,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            label,
            modifier = Modifier.weight(1f),
            color = Navy,
            fontWeight = FontWeight.Medium
        )

        OutlinedButton(
            onClick = { if (count > min) onChange(count - 1) },
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier.size(38.dp)
        ) {
            Text("−")
        }

        Text(
            count.toString(),
            modifier = Modifier.width(38.dp),
            color = Navy,
            textAlign = TextAlign.Center
        )

        OutlinedButton(
            onClick = { if (count < max) onChange(count + 1) },
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier.size(38.dp)
        ) {
            Text("+")
        }
    }
}

@Composable
fun ExplorePage() {
    val context = LocalContext.current
    var searchExpanded by remember { mutableStateOf(false) }
    var tripType by remember { mutableStateOf(TripType.ONE_WAY) }
    var from by remember { mutableStateOf("India") }
    var destination by remember { mutableStateOf("Anywhere") }
    var departureDate by remember { mutableStateOf<Long?>(null) }
    var returnDate by remember { mutableStateOf<Long?>(null) }
    var showDeparturePicker by remember { mutableStateOf(false) }
    var showReturnPicker by remember { mutableStateOf(false) }
    var showPassengerDialog by remember { mutableStateOf(false) }
    var adults by remember { mutableIntStateOf(1) }
    var children by remember { mutableIntStateOf(0) }
    var infants by remember { mutableIntStateOf(0) }
    var cabinClass by remember { mutableStateOf("Economy") }

    val dateFormat = remember {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    }

    fun dateText(value: Long?): String =
        value?.let { dateFormat.format(Date(it)) } ?: "Anytime"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppHeader()
        Spacer(modifier = Modifier.height(22.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = Color.White,
            shadowElevation = 3.dp,
            onClick = { searchExpanded = !searchExpanded }
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.width(36.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            "←",
                            color = Blue,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                from,
                                color = Navy,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f),
                                maxLines = 1
                            )

                            Box(
                                modifier = Modifier.width(28.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("-", color = Gray, fontSize = 18.sp)
                            }

                            Text(
                                destination,
                                color = Navy,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f),
                                maxLines = 1
                            )
                        }

                        Spacer(modifier = Modifier.height(7.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                dateText(departureDate),
                                color = Gray,
                                fontSize = 12.sp,
                                modifier = Modifier.weight(1f)
                            )

                            Box(
                                modifier = Modifier.width(28.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("-", color = Gray, fontSize = 12.sp)
                            }

                            Text(
                                dateText(returnDate),
                                color = Gray,
                                fontSize = 12.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        if (searchExpanded) {
            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TripTypeButton(
                    "One-way",
                    tripType == TripType.ONE_WAY,
                    Modifier.weight(1f)
                ) {
                    tripType = TripType.ONE_WAY
                    returnDate = null
                }

                TripTypeButton(
                    "Round-trip",
                    tripType == TripType.ROUND_TRIP,
                    Modifier.weight(1f)
                ) {
                    tripType = TripType.ROUND_TRIP
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            AirportField(
                "FROM",
                from,
                "Search country, city or airport"
            ) {
                from = it
            }

            Spacer(modifier = Modifier.height(10.dp))

            AirportField(
                "DESTINATION",
                destination,
                "Search country, city or airport"
            ) {
                destination = it
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DateField(
                    "FROM DATE",
                    dateText(departureDate),
                    Modifier.weight(1f)
                ) {
                    showDeparturePicker = true
                }

                if (tripType == TripType.ROUND_TRIP) {
                    DateField(
                        "TO DATE",
                        dateText(returnDate),
                        Modifier.weight(1f)
                    ) {
                        showReturnPicker = true
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    shadowElevation = 1.dp,
                    onClick = { showPassengerDialog = true }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            "TRAVELERS",
                            color = Gray,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            "${adults + children + infants} Travelers",
                            color = Navy,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    shadowElevation = 1.dp,
                    onClick = { showPassengerDialog = true }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            "CLASS",
                            color = Gray,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            cabinClass,
                            color = Navy,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    if (from.isBlank() || destination.isBlank()) {
                        Toast.makeText(
                            context,
                            "Enter origin and destination",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else if (
                        tripType == TripType.ROUND_TRIP &&
                        departureDate != null &&
                        returnDate != null &&
                        returnDate!! < departureDate!!
                    ) {
                        Toast.makeText(
                            context,
                            "Return date must be after departure date",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            context,
                            "Explore search form ready. Destination search is not connected yet.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth(0.82f)
                    .height(56.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Blue
                )
            ) {
                Text(
                    "Search",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            "Explore destinations",
            color = Navy,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Discover your next destination.",
            color = Gray,
            fontSize = 14.sp,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(18.dp))

        ExploreDestination("🌴", "Tropical Getaways")
        ExploreDestination("🏔️", "Mountain Escapes")
        ExploreDestination("🏙️", "Amazing Cities")
        ExploreDestination("🏖️", "Beach Destinations")
    }

    if (showDeparturePicker) {
        FlightDatePicker(
            departureDate,
            onDismiss = { showDeparturePicker = false }
        ) {
            departureDate = it
            if (returnDate != null && returnDate!! < it) {
                returnDate = null
            }
            showDeparturePicker = false
        }
    }

    if (showReturnPicker) {
        FlightDatePicker(
            returnDate,
            onDismiss = { showReturnPicker = false }
        ) {
            returnDate = it
            showReturnPicker = false
        }
    }

    if (showPassengerDialog) {
        PassengerDialog(
            adults,
            children,
            infants,
            cabinClass,
            { adults = it },
            { children = it },
            { infants = it },
            { cabinClass = it },
            { showPassengerDialog = false }
        )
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
                title,
                color = Navy,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
