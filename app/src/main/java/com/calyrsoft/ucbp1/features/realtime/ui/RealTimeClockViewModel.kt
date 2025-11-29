package com.calyrsoft.ucbp1.features.realtime.ui

import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.realtime.domain.TimeRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

class RealTimeClockViewModel(private val timeRepository: TimeRepository) : ViewModel() {

    private val _time = MutableStateFlow("Cargando...")
    val time: StateFlow<String> = _time

    // Formateador para mostrar la hora como HH:mm:ss
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")

    // Guardaremos la hora del servidor y el momento en que la obtuvimos
    private var initialServerTime: ZonedDateTime? = null
    private var initialDeviceUptime: Long = 0

    init {
        syncAndStartClock()
    }

    private fun syncAndStartClock() {
        viewModelScope.launch {
            // 1. Sincronizamos con el servidor
            timeRepository.fetchServerTime()
                .onSuccess { serverTime ->
                    initialServerTime = serverTime
                    // Guardamos el "momento" del reloj monotónico en que recibimos la hora
                    initialDeviceUptime = SystemClock.elapsedRealtime()

                    // 2. Iniciamos el reloj local que se actualiza cada segundo
                    startLocalTicker()
                }
                .onFailure {
                    _time.value = "Error"
                }
        }
    }

    private suspend fun startLocalTicker() {
        while (true) {
            val serverTime = initialServerTime ?: break // Salir si no hay hora inicial

            // Calculamos cuántos milisegundos han pasado en el dispositivo
            val elapsedMillis = SystemClock.elapsedRealtime() - initialDeviceUptime

            // Calculamos la hora real actual añadiendo el tiempo transcurrido
            val currentTime = serverTime.plusNanos(elapsedMillis * 1_000_000)

            // Actualizamos la UI
            _time.value = currentTime.format(timeFormatter)

            delay(1000) // Esperamos un segundo
        }
    }
}
