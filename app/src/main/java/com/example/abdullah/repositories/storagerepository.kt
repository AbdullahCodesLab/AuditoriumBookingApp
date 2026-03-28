package com.example.abdullah.repositories

import com.example.abdullah.onlinefile.CloudinaryUploadHelper

class storagerepository {
    fun uploadFile(filePath:String,onComplete: (Boolean,String?) -> Unit){
        CloudinaryUploadHelper().uploadFile(filePath,onComplete)
    }
}