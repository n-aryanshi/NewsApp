package com.example.newsapp.view.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.newsapp.view.screen.DetailScreen

import com.example.newsapp.view.screen.HomeScreen
import com.example.newsapp.viewModel.NewsViewModel

@Composable
fun NavInApp(viewModel: NewsViewModel, modifier: Modifier) {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Route.MainScreenRoute){

        composable<Route.MainScreenRoute>{
            HomeScreen(viewModel = viewModel, modifier = Modifier, navController = navController)
        }

        composable<Route.DetailScreenRoute>{

            val data = it.toRoute<Route.DetailScreenRoute>()

            DetailScreen(
                title = data.title,
                description = data.description,
                imageUrl = data.imageUrl,
                content = data.content,
                url = data.url
            )
        }


    }
}

