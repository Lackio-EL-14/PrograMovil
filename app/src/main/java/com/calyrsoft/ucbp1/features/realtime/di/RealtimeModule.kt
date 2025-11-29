package com.calyrsoft.ucbp1.features.realtime.di

import com.calyrsoft.ucbp1.features.realtime.data.TimeRepositoryImpl
import com.calyrsoft.ucbp1.features.realtime.data.remote.ApiService
import com.calyrsoft.ucbp1.features.realtime.domain.TimeRepository
import com.calyrsoft.ucbp1.features.realtime.ui.RealTimeClockViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val realtimeModule = module {
    // --- CONFIGURACIÓN REAL DE LA API ---
    single<ApiService> {
        Retrofit.Builder()
            .baseUrl("https://worldtimeapi.org/") //URL de la API pública
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    // --- Repositorio y ViewModel ---
    single<TimeRepository> { TimeRepositoryImpl(get()) }
    viewModel { RealTimeClockViewModel(get()) }
}
