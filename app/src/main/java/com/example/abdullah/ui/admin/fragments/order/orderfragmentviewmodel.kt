package com.example.abdullah.ui.admin.fragments.order

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.repositories.bookingrepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class orderfragmentviewmodel : ViewModel() {
    val Bookingrepository = bookingrepository()

    val failureMessage = MutableStateFlow<String?>(null)
    val data = MutableStateFlow<List<booking>?>(null)

    init {
        readbooking()
    }

    fun readbooking() {
        viewModelScope.launch {
            Bookingrepository.getbookings().catch {
                failureMessage.value = it.message
            }
                .collect {
                    data.value = it
                }
        }
    }
}