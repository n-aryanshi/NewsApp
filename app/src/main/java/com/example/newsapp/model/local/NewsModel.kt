package com.example.newsapp.model.local

import com.example.newsapp.model.remote.Article

data class NewsModel(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)