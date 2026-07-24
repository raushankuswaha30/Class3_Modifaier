package com.example.jetpack.anrodiebasic.c3_intent

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class Imageviewmodal: ViewModel() {
    var uri: Uri? by mutableStateOf(null)
        private set
    fun updateUri(newUri: Uri) {
        uri=newUri
    }
}