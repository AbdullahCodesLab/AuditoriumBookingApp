package com.example.abdullah.onlinefile

import android.content.Context
import android.util.Log
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback

class CloudinaryUploadHelper () {
    companion object{
        fun initializeCloudinary(context: Context) {
            val config = mapOf(

                "cloud_name" to "dcoozowpe",  // Replace with your Cloudinary cloud name
                "api_key" to "896363321398884",       // Replace with your Cloudinary API key
                "api_secret" to "Sds54lCxpnkXdr97CszHCCBCigg" // Replace with your Cloudinary API secret
            )
            // TODO: manage this shit together
            MediaManager.init(context, config)
        }
    }

    fun uploadFile(
        filePath: String,
        onComplete: (Boolean,String?) -> Unit
    ) {
        MediaManager.get().upload(filePath)
            .callback(object : UploadCallback {
                override fun onStart(requestId: String) {
                    Log.d("Cloudinary", "Upload started: $requestId")
                }

                override fun onProgress(requestId: String, bytes: Long, totalBytes: Long) {
                    val progress = (bytes.toDouble() / totalBytes * 100).toInt()
                    Log.d("Cloudinary", "Upload progress: $progress%")
                }

                override fun onSuccess(requestId: String, resultData: Map<*, *>) {
                    val fileUrl = (resultData["url"] as? String)?.replace("http://", "https://")
                    if (fileUrl != null) {
                        Log.d("Cloudinary", "Upload successful. URL: $fileUrl")
                        onComplete(true,fileUrl)
                    }
                }

                override fun onError(requestId: String?, error: ErrorInfo?) {
                    Log.e("Cloudinary", "Upload failed")
                    onComplete(false,error?.description)
                }

                override fun onReschedule(requestId: String?, error: ErrorInfo?) {
                    Log.e("Cloudinary", "Upload rescheduled")
                }

            }).dispatch()
    }



}