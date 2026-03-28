package com.example.abdullah.ui.admin.fragments.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.repositories.audiotoriumrepository
import com.example.abdullah.repositories.bookingrepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class Profileviewmodel : ViewModel() {

   val audiotoriumrepository= audiotoriumrepository()

    val Bookingrepository = bookingrepository()

    val failureMessage = MutableStateFlow<String?>(null)
    val bookingdata = MutableStateFlow<List<booking>?>(null)
    val properties = MutableStateFlow<List<audiotorium>?>(null)


    init {
        readbooking()
        readproperties()
    }

    fun readbooking() {
        viewModelScope.launch {
            Bookingrepository.getbookings().catch {
                failureMessage.value = it.message
            }
                .collect {
                    bookingdata.value = it
                }
        }
    }
    fun readproperties() {
        viewModelScope.launch {
            audiotoriumrepository.getaudiotorium().catch {
                failureMessage.value = it.message
            }
                .collect {
                    properties.value = it
                }
        }
    }
}