package com.rajesh.carapp.shared.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [VehicleStatusEntity::class], version = 1, exportSchema = false)
abstract class VehicleDatabase : RoomDatabase() {
    abstract fun vehicleStatusDao(): VehicleStatusDao
}
