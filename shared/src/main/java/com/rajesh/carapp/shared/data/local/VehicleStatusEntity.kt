package com.rajesh.carapp.shared.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.rajesh.carapp.shared.domain.model.VehicleStatus

@Entity(tableName = "vehicle_status")
data class VehicleStatusEntity(
    @field:PrimaryKey val id: Int,
    val label: String,
    val value: String,
    val detail: String
) {
    fun toDomain() = VehicleStatus(id, label, value, detail)

    companion object {
        fun fromDomain(status: VehicleStatus) = VehicleStatusEntity(
            id = status.id,
            label = status.label,
            value = status.value,
            detail = status.detail
        )
    }
}
