package com.switchcasetech.grouppurchases

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel():  ViewModel(){

    private val _isBottomBar = MutableLiveData<Boolean>()
    val isBottomBar: LiveData<Boolean> get() = _isBottomBar

    fun changeStatusBottomBar(flag: Boolean){
        _isBottomBar.value = flag
    }

}