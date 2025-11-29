package com.calyrsoft.ucbp1.features.realtime.domain

import java.time.ZonedDateTime

interface TimeRepository {
    suspend fun fetchServerTime(): Result<ZonedDateTime>
}
