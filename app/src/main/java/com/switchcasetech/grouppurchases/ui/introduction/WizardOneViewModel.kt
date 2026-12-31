package com.switchcasetech.grouppurchases.ui.introduction

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.categories.Category
import com.switchcasetech.domain.interactors.categories.GetCategories
import kotlinx.coroutines.launch

class WizardOneViewModel(
    private val getCategories: GetCategories
): ViewModel() {
    val getCategoriesViewState = MutableLiveData<Resource<List<Category>>>()

    fun getCategories(){
        viewModelScope.launch {
            runCatching {
                getCategoriesViewState.postValue(Resource.Loading(true))
                getCategories.invoke()
            }.onSuccess {
                getCategoriesViewState.postValue(Resource.Success(it))
            }.onFailure {
                getCategoriesViewState.postValue(Resource.Error(it.message.toString()))
            }
        }
    }
}