package com.switchcasetech.domain.di

import com.switchcasetech.domain.interactors.article.GetArticleById
import com.switchcasetech.domain.interactors.article.GetArticleByIdImpl
import com.switchcasetech.domain.interactors.article.GetArticleByCategory
import com.switchcasetech.domain.interactors.article.GetArticleByCategoryImpl
import com.switchcasetech.domain.interactors.article.GetArticleByName
import com.switchcasetech.domain.interactors.article.GetArticleByNameImpl
import com.switchcasetech.domain.interactors.article.GetArticlesDefault
import com.switchcasetech.domain.interactors.article.GetArticlesDefaultImpl
import com.switchcasetech.domain.interactors.categories.GetCategories
import com.switchcasetech.domain.interactors.categories.GetCategoriesImpl
import com.switchcasetech.domain.interactors.categories.GetCategory
import com.switchcasetech.domain.interactors.categories.GetCategoryImpl
import com.switchcasetech.domain.interactors.user.GetUserByEmail
import com.switchcasetech.domain.interactors.user.GetUserByEmailImpl
import com.switchcasetech.domain.interactors.user.GetUserById
import com.switchcasetech.domain.interactors.user.GetUserByIdImpl
import com.switchcasetech.domain.interactors.user.GetUserByName
import com.switchcasetech.domain.interactors.user.GetUserByNameImpl
import com.switchcasetech.domain.interactors.user.GetUsersList
import com.switchcasetech.domain.interactors.user.GetUsersListImpl
import org.koin.dsl.module

val interactionModule = module {
    factory<GetArticleById> { GetArticleByIdImpl(get()) }
    factory<GetArticleByCategory> { GetArticleByCategoryImpl(get()) }
    factory<GetCategories> { GetCategoriesImpl(get()) }
    factory<GetCategory> {GetCategoryImpl(get())}
    factory<GetUserById> { GetUserByIdImpl(get()) }
    factory<GetUserByEmail> {GetUserByEmailImpl(get()) }
    factory<GetUserByName> {GetUserByNameImpl(get())}
    factory<GetUsersList> { GetUsersListImpl(get()) }
    factory<GetArticleById> { GetArticleByIdImpl(get()) }
    factory<GetArticleByCategory> { GetArticleByCategoryImpl(get()) }
    factory<GetArticleByName> {GetArticleByNameImpl(get())}
    factory<GetArticlesDefault> { GetArticlesDefaultImpl(get()) }
}