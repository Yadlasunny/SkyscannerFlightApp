package com.example.skyscannerflightapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.skyscannerflightapp.ui.theme.SkyscannerFlightAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SkyscannerFlightAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FlightScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun FlightScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Flight Information\nFlight Number: SK 1234\n\nDeparture: JFK 10:30 AM\nArrival: LHR 11:45 PM",
        modifier = modifier
    )
}


@Preview(showBackground = true)
@Composable
fun FlightScreenPreview() {
    SkyscannerFlightAppTheme {
        FlightScreen()
    }
}
