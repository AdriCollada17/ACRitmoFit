package com.example.acritmofit

import android.app.Application
import com.example.acritmofit.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class RitmoFitApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@RitmoFitApp)
            modules(appModule)
        }
    }
}