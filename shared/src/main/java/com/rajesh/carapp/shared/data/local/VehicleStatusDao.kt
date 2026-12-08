package com.rajesh.carapp.shared.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VehicleStatusDao {
    @Query("SELECT * FROM vehicle_status ORDER BY id")
    fun observeAll(): Flow<List<VehicleStatusEntity>>

    @Query("SELECT COUNT(*) FROM vehicle_status")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<VehicleStatusEntity>)
}
