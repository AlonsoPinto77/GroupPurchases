package com.switchcasetech.grouppurchases.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.GoogleAuthProvider

import com.google.firebase.auth.auth
import com.google.firebase.Firebase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoadingCredential: LiveData<Boolean> get() = _isLoading

    fun onSignInWithGoogle(idToken: String){
        viewModelScope.launch(Dispatchers.IO) {
            val firebaseCredential = GoogleAuthProvider.getCredential(idToken, null)
            Firebase.auth.signInWithCredential(firebaseCredential).addOnCompleteListener {
                if (it.isSuccessful){
                    viewModelScope.launch(Dispatchers.Main) {
                        _isLoading.value = true
                    }
                }
            }

        }
    }
}