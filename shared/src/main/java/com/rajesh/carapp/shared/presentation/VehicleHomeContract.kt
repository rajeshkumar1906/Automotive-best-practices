package com.rajesh.carapp.shared.presentation

import com.rajesh.carapp.shared.domain.model.VehicleStatus

data class VehicleHomeState(
    val status: List<VehicleStatus> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

sealed interface VehicleHomeIntent {
    data object Load : VehicleHomeIntent
    data class StatusLoaded(val status: List<VehicleStatus>) : VehicleHomeIntent
    data class LoadFailed(val message: String) : VehicleHomeIntent
}

internal object VehicleHomeReducer {
    fun reduce(state: VehicleHomeState, intent: VehicleHomeIntent): VehicleHomeState =
        when (intent) {
            VehicleHomeIntent.Load -> state.copy(isLoading = true, errorMessage = null)
            is VehicleHomeIntent.StatusLoaded ->
                state.copy(status = intent.status, isLoading = false, errorMessage = null)
            is VehicleHomeIntent.LoadFailed ->
                state.copy(isLoading = false, errorMessage = intent.message)
        }
}
