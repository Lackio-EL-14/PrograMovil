package com.calyrsoft.ucbp1.features.realtime.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel

@Composable
fun RealTimeClock(
    viewModel: RealTimeClockViewModel = koinViewModel()
) {
    val currentTime by viewModel.time.collectAsState()

    Text(
        text = currentTime,
        style = MaterialTheme.typography.displayMedium
    )
}

@Preview(showBackground = true)
@Composable
fun RealTimeClockPreview() {
    // Para el preview, no necesitamos el ViewModel real
    Text(
        text = "10:30:55",
        style = MaterialTheme.typography.displayMedium
    )
}
