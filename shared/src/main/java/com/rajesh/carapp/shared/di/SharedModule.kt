package com.rajesh.carapp.shared.di

import androidx.room.Room
import com.rajesh.carapp.shared.data.local.VehicleDatabase
import com.rajesh.carapp.shared.data.repository.RoomVehicleStatusRepository
import com.rajesh.carapp.shared.domain.repository.VehicleStatusRepository
import com.rajesh.carapp.shared.presentation.VehicleHomeViewModelFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val sharedModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            VehicleDatabase::class.java,
            "vehicle-status.db"
        ).build()
    }
    single { get<VehicleDatabase>().vehicleStatusDao() }
    single<VehicleStatusRepository> { RoomVehicleStatusRepository(get()) }
    factory { VehicleHomeViewModelFactory(get()) }
}
