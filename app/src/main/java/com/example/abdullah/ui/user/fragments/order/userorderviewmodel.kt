package com.example.abdullah.ui.user.fragments.order

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.repositories.bookingrepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class userorderviewmodel  : ViewModel() {
    val Bookingrepository = bookingrepository()

    val failureMessage = MutableStateFlow<String?>(null)
    val data = MutableStateFlow<List<booking>?>(null)

    init {
        readHandcrafts()
    }

    fun readHandcrafts() {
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