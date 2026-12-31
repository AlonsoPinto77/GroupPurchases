package com.switchcasetech.grouppurchases.di

import com.switchcasetech.grouppurchases.utils.SharedUtils
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module{
    single { SharedUtils(get(), androidContext()) }
}
