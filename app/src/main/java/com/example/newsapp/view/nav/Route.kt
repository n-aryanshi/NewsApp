package com.example.newsapp.view.nav

import kotlinx.serialization.Serializable

sealed class Route {

    @Serializable
    object MainScreenRoute


    @Serializable
    data class DetailScreenRoute(
        val title: String,
        val description: String,
        val imageUrl: String,
        val content: String,
        val url: String
    )
}