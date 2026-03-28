package com.example.abdullah.repositories

import com.example.abdullah.modal_classes.audiotorium
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class audiotoriumrepository {
    val audiotoriumcollection = FirebaseFirestore.getInstance().collection("Audiotoriums")


    suspend fun saveaudiotorium(Audiotorium: audiotorium): Result<Boolean> {
        try {
            val document = audiotoriumcollection.document()
            Audiotorium.id = document.id
            document.set(Audiotorium).await()
            return Result.success(true)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    fun getaudiotorium() = audiotoriumcollection.snapshots().map { it.toObjects(audiotorium::class.java) }
}