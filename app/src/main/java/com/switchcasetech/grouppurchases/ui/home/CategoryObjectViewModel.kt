package com.switchcasetech.grouppurchases.ui.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.domain.interactors.article.GetArticleByCategory
import com.switchcasetech.domain.interactors.categories.Category
import com.switchcasetech.domain.interactors.categories.GetCategory
import kotlinx.coroutines.launch

class CategoryObjectViewModel(
    private val getCategory: GetCategory,
    private val getArticles: GetArticleByCategory
): ViewModel() {
    val getCategoryViewState = MutableLiveData<Resource<Category>>()
    val getArticlesViewState = MutableLiveData<Resource<List<Article>>>()

    fun getCategories(category : String){
        viewModelScope.launch {
            runCatching {
                getCategoryViewState.postValue(Resource.Loading(true))
                getCategory.invoke(category)
            }.onSuccess {
                getCategoryViewState.postValue(Resource.Success(it))
            }.onFailure {
                getCategoryViewState.postValue(Resource.Error(it.message.toString()))
            }
        }
    }

    fun getArticles(category : String){
        viewModelScope.launch {
            runCatching {
                getArticlesViewState.postValue(Resource.Loading(true))
                getArticles.invoke(category)
            }.onSuccess {
                getArticlesViewState.postValue(Resource.Success(it))
            }.onFailure {
                getArticlesViewState.postValue(Resource.Error(it.message.toString()))
            }
        }
    }
}