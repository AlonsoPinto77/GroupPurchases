package com.switchcasetech.data.di

import com.switchcasetech.data.utils.LocalStorage
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val repositoryModule = module {
    single {LocalStorage(androidContext())}
}