package com.example.abdullah.audiotorium

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.repositories.audiotoriumrepository
import com.example.abdullah.repositories.storagerepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class Addaudioviewmodel : ViewModel() {

    val Audiotoriumrepository = audiotoriumrepository()
    val storageRepository = storagerepository()

    val isSuccessfullySaved = MutableStateFlow<Boolean?>(null)
    val failureMessage = MutableStateFlow<String?>(null)

    fun uploadImageAndSaveAudiotorium(imagePath: String, Audiotorium: audiotorium) {
        storageRepository.uploadFile(imagePath, onComplete = { success, result ->
            if (success) {
                Audiotorium.image=result!!
                saveAudiotorium(Audiotorium)
            }
            else failureMessage.value=result
        })
    }
    fun saveAudiotorium(Audiotorium: audiotorium) {
        viewModelScope.launch {
            val result = Audiotoriumrepository.saveaudiotorium(Audiotorium)
            if (result.isSuccess) {
                isSuccessfullySaved.value = true
            } else {
                failureMessage.value = result.exceptionOrNull()?.message
            }
        }
    }

}