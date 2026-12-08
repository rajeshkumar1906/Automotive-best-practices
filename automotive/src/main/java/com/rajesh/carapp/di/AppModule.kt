package com.rajesh.carapp.di

import com.rajesh.carapp.shared.di.sharedModule
import org.koin.core.module.Module

/** Compatibility alias; dependency bindings are defined in :shared. */
val appModule: Module
    get() = sharedModule
