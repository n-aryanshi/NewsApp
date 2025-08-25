package com.example.newsapp.network

import com.example.newsapp.model.local.NewsModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("top-headlines") //given only endpoint

    suspend fun getTopHeadlines(
        @Query("sources") sources: String = "techcrunch",
        @Query("apiKey") apiKey: String = "b2d9b24a090e45598ac91563472a1259"
    ) : Response<NewsModel>
}

//https://newsapi.org/v2/top-headlines?sources=techcrunch&apiKey=b2d9b24a090e45598ac91563472a1259

