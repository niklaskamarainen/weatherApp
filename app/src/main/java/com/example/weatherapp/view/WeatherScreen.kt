package com.example.weatherapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.viewmodel.WeatherViewModel
import coil.compose.AsyncImage


@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel()
) {

    var city by remember { mutableStateOf("Helsinki") }
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("Kaupunki") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.fetchWeather(city) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Hae sää")
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.error != null -> {
                Text(
                    text = uiState.error ?: "Virhe",
                    color = MaterialTheme.colorScheme.error
                )
            }

            uiState.weather != null -> {
                val weather = uiState.weather!!

                Text(
                    text = weather.city.uppercase(),
                    style = MaterialTheme.typography.headlineLarge
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${weather.temperature.toInt()} °C",
                        style = MaterialTheme.typography.displayMedium
                        )

                    Spacer(modifier = Modifier.height(16.dp))

                    val iconUrl = "https://openweathermap.org/img/wn/${weather.icon}@4x.png"

                    AsyncImage(
                        model = iconUrl,
                        contentDescription = "Sääkuvake",
                        modifier = Modifier.size(120.dp)
                    )
                }

            }
        }
    }
}
