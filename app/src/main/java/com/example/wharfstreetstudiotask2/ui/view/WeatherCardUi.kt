package com.example.wharfstreetstudiotask2.ui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.wharfstreetstudiotask2.R

@Composable
fun WeatherCard(
    temperature: Double?,
    windSpeed: Double?,
    humidity: Double?,
    dateTime: String,
) {
    Card(
        shape = RoundedCornerShape(32.dp),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .height(240.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1E3C72).copy(alpha = 0.5f),
                            Color(0xFF2A5298).copy(alpha = 0.7f),
                            Color(0xFF192298).copy(alpha = 0.9f)
                        )
                    )
                )
                .fillMaxSize()
                .padding(15.dp)
        ) {

            // Weather Icon + Temperature
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.cloud), // Use painterResource
                    contentDescription = "Weather Icon",
                    modifier = Modifier.size(80.dp),
                )

                Text(
                    text = "$temperature °C",
                    style = MaterialTheme.typography.displayMedium.copy(
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }

            // Bottom Info Box
            Card(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Gray.copy(alpha = 0.15f)
                ),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.4f)),
            ) {
                Row(
                    modifier = Modifier
                        .padding(vertical = 16.dp, horizontal = 8.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    WeatherInfoItem(
                        icon = R.drawable.windspeed,
                        value = "Speed - $windSpeed "
                    )
                    WeatherInfoItem(
                        icon = R.drawable.winddirection,
                        value = "Humid - $humidity "
                    )
                    WeatherInfoItem(
                        icon = R.drawable.time,
                        value = "Time - $dateTime "
                    )
                }
            }
        }
    }
}

@Composable
fun WeatherInfoItem(icon: Int, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = "Wind Speed Icon",
            colorFilter = ColorFilter.tint(Color.White),
            modifier = Modifier.size(30.dp),
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(color = Color.White)
        )
    }
}

