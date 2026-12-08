package com.rajesh.carapp.shared.domain.repository

import com.rajesh.carapp.shared.domain.model.VehicleStatus
import kotlinx.coroutines.flow.Flow

interface VehicleStatusRepository {
    fun observeStatus(): Flow<List<VehicleStatus>>
    suspend fun ensureDefaults()
}
