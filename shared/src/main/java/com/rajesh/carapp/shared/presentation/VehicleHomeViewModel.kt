package com.rajesh.carapp.shared.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rajesh.carapp.shared.domain.repository.VehicleStatusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class VehicleHomeViewModel(
    private val repository: VehicleStatusRepository
) : ViewModel() {
    private val mutableState = MutableStateFlow(VehicleHomeState())
    val state = mutableState.asStateFlow()

    init {
        dispatch(VehicleHomeIntent.Load)
    }

    private fun dispatch(intent: VehicleHomeIntent) {
        mutableState.update { VehicleHomeReducer.reduce(it, intent) }
        if (intent == VehicleHomeIntent.Load) loadVehicleStatus()
    }

    private fun loadVehicleStatus() {
        viewModelScope.launch {
            runCatching { repository.ensureDefaults() }
            repository.observeStatus()
                .catch { error ->
                    dispatch(VehicleHomeIntent.LoadFailed(error.message ?: "Unable to load vehicle status"))
                }
                .collect { status ->
                    dispatch(VehicleHomeIntent.StatusLoaded(status))
                }
        }
    }

    class Factory(
        private val repository: VehicleStatusRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(VehicleHomeViewModel::class.java))
            return VehicleHomeViewModel(repository) as T
        }
    }
}

/** Use this factory from UI modules to create the shared ViewModel via their lifecycle owner. */
typealias VehicleHomeViewModelFactory = VehicleHomeViewModel.Factory
