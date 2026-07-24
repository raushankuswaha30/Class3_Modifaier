package com.example.jetpack.Class13NavBar

import kotlinx.serialization.Serializable

@Serializable
sealed class NavClass {
    @Serializable
    object Home : NavClass()
    @Serializable
    object Notification: NavClass()
    @Serializable
    object Profile: NavClass()
    @Serializable
    object Search: NavClass()
}