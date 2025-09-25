package com.example.wharfstreetstudiotask2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.wharfstreetstudiotask2.ui.formatDateTime
import com.example.wharfstreetstudiotask2.viewmodel.WeatherViewModel

@Composable
fun WeatherAppUI(viewModel: WeatherViewModel = hiltViewModel()) {
    val weather = viewModel.weather.collectAsState().value

    // Fetch weather once
    LaunchedEffect(Unit) {
        viewModel.fetchWeather(40.71, -74.01)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        Color.Blue.copy(alpha = 0.2f),
                        Color.Red.copy(alpha = 0.3f)
                    )
                )
            )
            .padding(top = 50.dp),
        contentAlignment = if (weather != null) Alignment.TopCenter else Alignment.Center
    ) {


        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Weather Data",
                style = MaterialTheme.typography.displayMedium.copy(
                    color = Color.Black.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Bold
                )
            )
            if (weather != null) {
                WeatherCard(
                    temperature = weather.current_weather.temperature,
                    windSpeed = weather.current_weather.windspeed,
                    humidity = weather.current_weather.winddirection,
                    dateTime = formatDateTime(weather.current_weather.time)
                )
            } else {
                CircularProgressIndicator(color = Color.White)
            }
        }
    }
}
