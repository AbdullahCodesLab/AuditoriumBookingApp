package com.example.abdullah.ui.user.fragments.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.repositories.audiotoriumrepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class userfavouriteviewmodel : ViewModel(){


    val Audiotoriumrepository = audiotoriumrepository()

    val failureMessage = MutableStateFlow<String?>(null)
    val data = MutableStateFlow<List<audiotorium>?>(null)

    init {
        readcart()
    }

    fun readcart() {
        viewModelScope.launch {
            Audiotoriumrepository.getaudiotorium().catch {
                failureMessage.value = it.message
            }
                .collect {
                    data.value = it
                }
        }
    }


}