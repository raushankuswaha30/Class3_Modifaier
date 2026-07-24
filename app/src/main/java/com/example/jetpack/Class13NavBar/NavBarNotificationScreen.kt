package com.example.jetpack.Class13NavBar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun NavBarNotificationScreen(navController: NavHostController) {
    Scaffold(
        bottomBar = {MyNavBar(navController, "Notification")}
    ) {innerpadding ->
       Column(
           modifier = Modifier.fillMaxSize().padding(innerpadding),
           horizontalAlignment = Alignment.CenterHorizontally,
           verticalArrangement = Arrangement.Center
       ) {
           Text(text = "Notification Screen!", fontSize = 30.sp, fontWeight = FontWeight.Bold)
       }
    }
}