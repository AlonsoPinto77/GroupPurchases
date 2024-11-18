package com.switchcasetech.grouppurchases.ui.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.domain.interactors.article.GetArticlesDefault
import kotlinx.coroutines.launch

class HomeDefaultViewModel(
    private val getArticles: GetArticlesDefault
) : ViewModel() {
    val getArticlesDefaultViewState = MutableLiveData<Resource<List<Article>>>()

    fun getArticlesDefault(){
        viewModelScope.launch {
            runCatching {
                getArticlesDefaultViewState.postValue(Resource.Loading(true))
                getArticles.invoke()
            }.onSuccess {
                getArticlesDefaultViewState.postValue(Resource.Success(it))
            }.onFailure {
                getArticlesDefaultViewState.postValue(Resource.Error(it.message.toString()))
            }
        }
    }
}