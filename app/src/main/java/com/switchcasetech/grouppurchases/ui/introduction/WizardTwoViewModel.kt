package com.switchcasetech.grouppurchases.ui.introduction

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.user.GetUserByName
import com.switchcasetech.domain.interactors.user.User
import kotlinx.coroutines.launch

class WizardTwoViewModel(
    private val getUsers: GetUserByName
) : ViewModel(){
    val getUsersViewState = MutableLiveData<Resource<List<User>>>()

    fun getUsersbyName(name : String){
        viewModelScope.launch {
            runCatching {
                getUsersViewState.postValue(Resource.Loading(true))
                getUsers.invoke(name)
            }.onSuccess {
                getUsersViewState.postValue(Resource.Success(it))
            }.onFailure {
                getUsersViewState.postValue(Resource.Error(it.message.toString()))
            }
        }
    }
}