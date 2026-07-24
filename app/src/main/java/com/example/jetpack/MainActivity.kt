package com.example.jetpack

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import coil3.compose.AsyncImage
import com.example.jetpack.anrodiebasic.c3_intent.Imageviewmodal
import com.example.jetpack.anrodiebasic.c3_intent.SecondActivity

class MainActivity : ComponentActivity() {
    // view modal (C2)
    //    private val viewModal: ScoreModal by viewModels()

    // view modal (c3)
    private val viewModal: Imageviewmodal by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        println("onCreate() called!")
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AsyncImage(
                        model = viewModal.uri,
                        contentDescription = null
                    )
                    Text(text = "Main Activity")
                    Button(onClick = {
                        val intent = Intent(
                            //applicationContext,
                            this@MainActivity,
                            SecondActivity::class.java
                        )
                        startActivity(intent)
                    }) {
                        Text(text = "Go to Second activity")
                    }
                    Button(onClick = {
                        val intent = Intent(Intent.ACTION_VIEW)
                        intent.data = Uri.parse("")
                        startActivity(intent)
                    }) {
                        Text(text = "Go to AnDev fromula")
                    }
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_MAIN)
                            intent.setPackage("com.google.android.apps.maps")
                            try {
                                startActivity(intent)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    ) {
                        Text(text = "Go to Map App")
                        // go to trminal and write command : adb devices
                        // adb shell
                        // pm list pacakages
                    }
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SEND)
                            intent.type = "text/plain"
                            intent.putExtra(Intent.EXTRA_TEXT, "Hii i am from Bihar and You")
                            startActivity(Intent.createChooser(intent, "Share to"))
                        }
                    ) {
                        Text(text = "Send text Massage")
                    }
                }
//            ViewModelExample(viewModal)
            }
        }
        val uri = intent.getParcelableExtra(
            Intent.EXTRA_STREAM, Uri::class.java
        )
        if (uri != null) {
            viewModal.updateUri(uri)
        }
    }
}


