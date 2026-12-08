package com.rajesh.carapp

import android.app.Application
import com.rajesh.carapp.shared.di.sharedModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class CarApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CarApplication)
            modules(sharedModule)
        }
    }
}
