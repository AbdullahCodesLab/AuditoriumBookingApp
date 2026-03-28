package com.example.abdullah.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.modal_classes.favourites
import com.example.abdullah.repositories.authrepository
import com.example.abdullah.repositories.favouriterepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class favouriteviewmodel: ViewModel() {

    val Favouriterepository = favouriterepository()

    val failureMessage = MutableStateFlow<String?>(null)
    val data = MutableStateFlow<List<favourites>?>(null)
    val isSaving= MutableStateFlow<Boolean>(false)
    val isSaved= MutableStateFlow<Boolean?>(null)
    val authRepository= authrepository()


    init {
        readcart()
    }

    fun readcart() {
        viewModelScope.launch {
            Favouriterepository.getfavourites().catch {
                failureMessage.value = it.message
            }
                .collect {
                    data.value = it
                }
        }
    }

    fun getCurrentUser() = authRepository.getCurrentUser()

    fun savefavourite(favourites: favourites){
        viewModelScope.launch {
            val result=Favouriterepository.savefavourites(favourites)
            isSaving.value=false
            if (result.isSuccess){
                isSaved.value=true
            }else{
                failureMessage.value=result.exceptionOrNull()?.message
            }
        }
    }

}