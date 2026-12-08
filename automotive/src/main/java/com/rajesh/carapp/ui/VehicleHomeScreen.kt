package com.rajesh.carapp.ui

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.ItemList
import androidx.car.app.model.ListTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.lifecycleScope
import com.rajesh.carapp.shared.presentation.VehicleHomeState
import com.rajesh.carapp.shared.presentation.VehicleHomeViewModel
import com.rajesh.carapp.shared.presentation.VehicleHomeViewModelFactory
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class VehicleHomeScreen(carContext: CarContext) : Screen(carContext), KoinComponent {
    private val viewModelFactory: VehicleHomeViewModelFactory by inject()
    private val viewModelStore = ViewModelStore()
    private var state = VehicleHomeState()
    private var observeJob: Job? = null

    private val viewModel: VehicleHomeViewModel by lazy {
        ViewModelProvider(viewModelStore, viewModelFactory)[VehicleHomeViewModel::class.java]
    }

    init {
        lifecycle.addObserver(
            LifecycleEventObserver { _, event ->
                when (event) {
                    Lifecycle.Event.ON_START -> observeState()
                    Lifecycle.Event.ON_STOP -> observeJob?.cancel()
                    Lifecycle.Event.ON_DESTROY -> viewModelStore.clear()
                    else -> Unit
                }
            }
        )
    }

    private fun observeState() {
        observeJob?.cancel()
        observeJob = lifecycleScope.launch {
            viewModel.state.collect { newState ->
                state = newState
                invalidate()
            }
        }
    }

    override fun onGetTemplate(): Template {
        val rows = ItemList.Builder()
        state.status.forEach { item ->
            rows.addItem(
                Row.Builder()
                    .setTitle(item.label)
                    .addText(item.value)
                    .addText(item.detail)
                    .build()
            )
        }

        if (state.status.isEmpty()) {
            rows.addItem(
                Row.Builder()
                    .setTitle(if (state.isLoading) "Loading vehicle status" else "No vehicle data")
                    .addText(state.errorMessage ?: "Vehicle status will appear here")
                    .build()
            )
        }

        return ListTemplate.Builder()
            .setSingleList(rows.build())
            .setTitle("Vehicle overview")
            .setHeaderAction(Action.APP_ICON)
            .build()
    }
}
