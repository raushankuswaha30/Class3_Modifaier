package com.example.jetpack.anrodiebasic.c2_viewmodal

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

    class ScoreModal: ViewModel()  {
    var score by mutableStateOf(value=0)
    private set
    fun increaseScore(){
        score++
    }
    fun decreaseScore(){
        score--

    }
}