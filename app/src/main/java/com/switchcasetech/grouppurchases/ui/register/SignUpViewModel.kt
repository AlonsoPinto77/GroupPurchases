package com.switchcasetech.grouppurchases.ui.register

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SignUpViewModel : ViewModel(){

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoadingCredential: LiveData<Boolean> get() = _isLoading

    fun onSignUpWithGoogle(idToken: String){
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