package com.example.newsapp.view.screen

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.newsapp.view.nav.Route
import com.example.newsapp.viewModel.NewsViewModel

@Composable
fun HomeScreen(viewModel: NewsViewModel, modifier: Modifier = Modifier, navController: NavController) {

    val res = viewModel.res.value?.articles ?: emptyList()
    // Show loading indicator if data is null or empty
    if (res.isNullOrEmpty()) {
        // Show a centered CircularProgressIndicator
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(8.dp))
            Text("Loading News...")
        }
    } else {
        // Show the list when data is available
        LazyColumn(
            modifier = modifier
                .padding(horizontal = 8.dp)
        ) {
            items(res) {
                EachCard(
                    title = it.title,
                    imageUrl = it.urlToImage,
                    onClick = {
                        navController.navigate(
                            Route.DetailScreenRoute(
                                title = it.title,
                                url = it.url,
                                description = it.description,
                                imageUrl = it.urlToImage,
                                content = it.content
                            )
                        )
                    }
                )
            }
        }
    }
}

//@Preview(showBackground = true)
@Composable
fun EachCard(
    title: String?,
    imageUrl: String?,
    onClick:() -> Unit,//highorder function

) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ){

            if(imageUrl != null){
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    onError = { Log.e("ImageError", "Image failed to load: $imageUrl") },
                    onSuccess = { Log.d("ImageSuccess", "Loaded image: $imageUrl") },
                    modifier = Modifier.padding(2.dp)
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }else{
                Image(
                    imageVector = Icons.Default.Face,
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .padding(8.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))

            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ){


                    Text(
                        text = title ?: "Title not found",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 16.sp
                        ),
                        maxLines = 2
                    )


            }
        }
    }
}