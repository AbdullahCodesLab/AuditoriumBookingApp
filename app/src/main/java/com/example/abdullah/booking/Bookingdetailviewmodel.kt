package com.example.abdullah.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.repositories.bookingrepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class Bookingdetailviewmodel: ViewModel() {
    val Bookingrepository= bookingrepository()

    val isUpdated= MutableStateFlow<Boolean?>(null)
    val failureMessage= MutableStateFlow<String?>(null)

    public fun updatebooking(Booking: booking){
        viewModelScope.launch {
            val result=Bookingrepository.updateBooking(Booking)
            if (result.isSuccess)
                isUpdated.value=true
            else
                failureMessage.value=result.exceptionOrNull()?.message
        }
    }
}