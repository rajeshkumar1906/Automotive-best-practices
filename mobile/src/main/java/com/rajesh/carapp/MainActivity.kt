package com.rajesh.carapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.rajesh.carapp.shared.domain.repository.VehicleStatusRepository
import com.rajesh.carapp.shared.presentation.VehicleHomeViewModel
import com.rajesh.carapp.ui.VehicleHomeScreen
import com.rajesh.carapp.ui.theme.CarAppTheme
import org.koin.core.context.GlobalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = GlobalContext.get().get<VehicleStatusRepository>()
        val viewModel = ViewModelProvider(
            this,
            VehicleHomeViewModel.Factory(repository)
        )[VehicleHomeViewModel::class.java]

        setContent {
            CarAppTheme {
                VehicleHomeScreen(viewModel)
            }
        }
    }
}
