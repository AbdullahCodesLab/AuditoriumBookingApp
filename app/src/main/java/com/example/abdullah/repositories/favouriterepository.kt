package com.example.abdullah.repositories

import com.example.abdullah.modal_classes.favourites
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class favouriterepository {
    val favouritecollection = FirebaseFirestore.getInstance().collection("Favourites")

    suspend fun savefavourites(Favourites: favourites): Result<Boolean> {
        try {
            val document = favouritecollection.document()
            Favourites.id = document.id
            document.set(Favourites).await()
            return Result.success(true)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
    suspend fun updatefavourites(Favourites: favourites): Result<Boolean> {
        try {
            val document = favouritecollection.document(Favourites.id)
            document.set(Favourites).await()
            return Result.success(true)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    fun getfavourites() = favouritecollection.snapshots().map { it.toObjects(favourites::class.java) }
}