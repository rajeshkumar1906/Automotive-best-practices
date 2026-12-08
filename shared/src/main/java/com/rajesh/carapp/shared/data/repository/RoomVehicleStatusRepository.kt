package com.rajesh.carapp.shared.data.repository

import com.rajesh.carapp.shared.data.local.VehicleStatusDao
import com.rajesh.carapp.shared.data.local.VehicleStatusEntity
import com.rajesh.carapp.shared.domain.model.VehicleStatus
import com.rajesh.carapp.shared.domain.repository.VehicleStatusRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomVehicleStatusRepository(
    private val dao: VehicleStatusDao
) : VehicleStatusRepository {
    override fun observeStatus(): Flow<List<VehicleStatus>> =
        dao.observeAll().map { entities -> entities.map(VehicleStatusEntity::toDomain) }

    override suspend fun ensureDefaults() {
        if (dao.count() == 0) {
            dao.insertAll(
                listOf(
                    VehicleStatus(1, "Battery", "82%", "Estimated charge"),
                    VehicleStatus(2, "Range", "286 km", "Estimated remaining range"),
                    VehicleStatus(3, "Tyres", "All good", "No alerts reported")
                ).map(VehicleStatusEntity::fromDomain)
            )
        }
    }
}
