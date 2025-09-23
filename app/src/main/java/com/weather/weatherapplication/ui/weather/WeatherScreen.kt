package com.weather.weatherapplication.ui.weather

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = hiltViewModel()) {
    var city by remember { mutableStateOf("Kochi") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row {
            TextField(
                value = city,
                onValueChange = { city = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Enter city") }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { viewModel.fetchWeather(city) }) {
                Text("Search")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        val forecast by viewModel.forecast.collectAsState()

        LazyColumn {
            items(forecast) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(item.date, modifier = Modifier.weight(1f))
                        Text("${item.temperature}°C", modifier = Modifier.weight(1f))
                        Text(item.condition, modifier = Modifier.weight(1f))
                        AsyncImage(model = "https://openweathermap.org/img/w/${item.icon}.png", contentDescription = null)
                    }
                }
            }
        }
    }
}