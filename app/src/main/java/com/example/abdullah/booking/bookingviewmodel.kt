package com.example.abdullah.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.repositories.authrepository
import com.example.abdullah.repositories.bookingrepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class bookingviewmodel : ViewModel() {

    val BookRepository = bookingrepository()
    val authRepository = authrepository()

    val isSaving = MutableStateFlow(false)
    val isSaved = MutableStateFlow<Boolean?>(null)
    val failureMessage = MutableStateFlow<String?>(null)

    fun getCurrentUser() = authRepository.getCurrentUser()

    fun saveOrder(Booking: booking) {
        viewModelScope.launch {
            isSaving.value = true
            val result = BookRepository.savebooking(Booking)
            isSaving.value = false

            if (result.isSuccess) {
                isSaved.value = true
            } else {
                failureMessage.value = result.exceptionOrNull()?.message
            }
        }
    }
}