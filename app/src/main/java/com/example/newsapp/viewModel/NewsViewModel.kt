package com.example.newsapp.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.model.local.NewsModel
import com.example.newsapp.repository.Repo
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers

class NewsViewModel(): ViewModel() { //ui manager

    val res = mutableStateOf<NewsModel?>(null) //to make the state of received data; it is changeable

    val repo = Repo() //gives the info of repo

    init{
        fetchData()
    }

    fun fetchData(){

        viewModelScope.launch(Dispatchers.IO){
            val data = repo.fetchNewsFromApi()
            res.value = data.body()!!
        }

    }
}