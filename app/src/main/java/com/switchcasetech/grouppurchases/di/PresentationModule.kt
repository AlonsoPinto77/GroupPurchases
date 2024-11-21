package com.switchcasetech.grouppurchases.di

import com.switchcasetech.data.di.networkModule
import com.switchcasetech.data.di.repositoryModule
import com.switchcasetech.domain.di.interactionModule
import com.switchcasetech.grouppurchases.ui.home.CategoryObjectViewModel
import com.switchcasetech.grouppurchases.ui.home.HomeDefaultViewModel
import com.switchcasetech.grouppurchases.ui.home.HomeViewModel
import com.switchcasetech.grouppurchases.ui.introduction.WizardOneFragment
import com.switchcasetech.grouppurchases.ui.introduction.WizardOneViewModel
import com.switchcasetech.grouppurchases.ui.introduction.WizardTwoViewModel
import com.switchcasetech.grouppurchases.ui.login.LoginViewModel
import com.switchcasetech.grouppurchases.ui.purchases.ArticleDetailViewModel
import com.switchcasetech.grouppurchases.ui.purchases.AutoMatchViewModel
import com.switchcasetech.grouppurchases.ui.register.SignUpViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val coreModules = module{
    includes(interactionModule)
}

val dataModules = module {
    includes(networkModule, repositoryModule)
}

val presentationModule = module {
    viewModel { HomeViewModel() }
    viewModel { WizardOneViewModel(get()) }
    viewModel { WizardTwoViewModel(get()) }
    viewModel { LoginViewModel() }
    viewModel { SignUpViewModel() }
    viewModel { CategoryObjectViewModel(get(), get())}
    viewModel { HomeDefaultViewModel(get()) }
    viewModel { ArticleDetailViewModel(get()) }
    viewModel { AutoMatchViewModel(get()) }

}