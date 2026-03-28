package com.example.abdullah.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.repositories.authrepository
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class authviewmodel: ViewModel() {

    val authRepository= authrepository()

    val currentUser= MutableStateFlow<FirebaseUser?>(null)
    val failureMessage= MutableStateFlow<String?>(null)
    val resetResponse= MutableStateFlow<Boolean?>(null)

    fun login(email:String,password:String){
        viewModelScope.launch {
            val result=authRepository.login(email,password)
            if (result.isSuccess){
                currentUser.value=result.getOrThrow()
            }else{
                failureMessage.value=result.exceptionOrNull()?.message
            }
        }
    }
    fun resetPassword(email:String){
        viewModelScope.launch {
            val result=authRepository.resetPassword(email)
            if (result.isSuccess){
                resetResponse.value=result.getOrThrow()
            }else{
                failureMessage.value=result.exceptionOrNull()?.message
            }
        }
    }
    fun signUp(email:String,password:String,name:String){
        viewModelScope.launch {
            val result=authRepository.signup(email,password,name)
            if (result.isSuccess){
                currentUser.value=result.getOrThrow()
            }else{
                failureMessage.value=result.exceptionOrNull()?.message
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            val result = authRepository.logout()
            if (result.isSuccess) {
                currentUser.value = null
            }
        }
    }

    fun checkUser(){
        currentUser.value=authRepository.getCurrentUser()
    }
}