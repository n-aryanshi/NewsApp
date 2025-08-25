package com.example.newsapp.repository

import com.example.newsapp.model.local.NewsModel
import com.example.newsapp.network.RetrofitClient
import retrofit2.Response

class Repo {
    suspend fun fetchNewsFromApi() : Response<NewsModel>{
        return RetrofitClient.retrofit.getTopHeadlines()
    }
}