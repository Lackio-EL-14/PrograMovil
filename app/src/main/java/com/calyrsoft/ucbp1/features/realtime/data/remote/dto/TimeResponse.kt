package com.calyrsoft.ucbp1.features.realtime.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TimeResponse(
    // Mapeamos el campo "datetime" de la respuesta JSON de la API
    @SerializedName("datetime")
    val serverTime: String
)
