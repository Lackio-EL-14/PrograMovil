package com.calyrsoft.ucbp1.features.realtime.data.remote

import com.calyrsoft.ucbp1.features.realtime.data.remote.dto.TimeResponse
import retrofit2.http.GET

interface ApiService {
    @GET("api/ip")
    suspend fun getCurrentServerTime(): TimeResponse
}
