package com.example.abdullah.repositories

import com.example.abdullah.modal_classes.booking
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class bookingrepository {
    val bookingCollection = FirebaseFirestore.getInstance().collection("bookings")


    suspend fun savebooking(Booking: booking): Result<Boolean> {
        try {
            val document = bookingCollection.document()
            Booking.id = document.id
            document.set(Booking).await()
            return Result.success(true)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
    suspend fun updateBooking(Booking: booking): Result<Boolean> {
        try {
            val document = bookingCollection.document(Booking.id)
            document.set(Booking).await()
            return Result.success(true)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    fun getbookings() = bookingCollection.snapshots().map { it.toObjects(booking::class.java) }

}