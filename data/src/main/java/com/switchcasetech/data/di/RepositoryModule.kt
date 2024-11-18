package com.switchcasetech.data.di

import com.switchcasetech.data.repositories.article.ArticleRepositoryImpl
import com.switchcasetech.data.repositories.categories.CategoryRepositoryImpl
import com.switchcasetech.data.repositories.user.UserRepositoryImpl
import com.switchcasetech.data.utils.LocalStorage
import com.switchcasetech.data.utils.NetworkUtils
import com.switchcasetech.data.utils.NetworkUtilsImpl
import com.switchcasetech.domain.interactors.article.ArticleRepository
import com.switchcasetech.domain.interactors.categories.CategoryRepository
import com.switchcasetech.domain.interactors.user.UserRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val repositoryModule = module {
    single {LocalStorage(androidContext())}

    factory<NetworkUtils> {NetworkUtilsImpl(get())}
    factory<UserRepository>{UserRepositoryImpl(get())}
    factory<CategoryRepository> { CategoryRepositoryImpl(get())}
    factory<ArticleRepository> { ArticleRepositoryImpl(get()) }
}