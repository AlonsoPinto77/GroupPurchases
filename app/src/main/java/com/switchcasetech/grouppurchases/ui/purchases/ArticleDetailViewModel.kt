package com.switchcasetech.grouppurchases.ui.purchases

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.domain.interactors.article.GetArticleById
import kotlinx.coroutines.launch

class ArticleDetailViewModel(private val getArticleById: GetArticleById) : ViewModel() {
    val getArticleViewState = MutableLiveData<Resource<Article>>()

    fun getArticleById(articleId : Int) {
        viewModelScope.launch {
            runCatching {
                getArticleViewState.postValue(Resource.Loading(true))
                getArticleById.invoke(articleId)
            }.onSuccess {
                getArticleViewState.postValue(Resource.Success(it))
            }.onFailure {
                getArticleViewState.postValue(Resource.Error(it.message.toString()))
            }
        }
    }
}