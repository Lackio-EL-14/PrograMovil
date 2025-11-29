package com.calyrsoft.ucbp1.features.realtime.data

import com.calyrsoft.ucbp1.features.realtime.data.remote.ApiService
import com.calyrsoft.ucbp1.features.realtime.domain.TimeRepository
import java.time.ZonedDateTime

class TimeRepositoryImpl(private val apiService: ApiService) : TimeRepository {
    override suspend fun fetchServerTime(): Result<ZonedDateTime> {
        return try {
            val response = apiService.getCurrentServerTime()
            // Convertimos el string a un objeto de fecha y hora real
            Result.success(ZonedDateTime.parse(response.serverTime))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
