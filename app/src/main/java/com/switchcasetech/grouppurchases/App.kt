package com.switchcasetech.grouppurchases

import android.app.Application
import com.switchcasetech.grouppurchases.di.appModule
import com.switchcasetech.grouppurchases.di.coreModules
import com.switchcasetech.grouppurchases.di.dataModules
import com.switchcasetech.grouppurchases.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class App  :Application() {
    override fun onCreate(){
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(coreModules, dataModules, presentationModule, appModule )
            androidLogger()
        }
    }
}