package com.example.newsapp.view.screen


import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.sp
import coil3.compose.SubcomposeAsyncImage
import androidx.core.net.toUri

@Composable
fun DetailScreen(
    title: String?,
    description: String?,
    imageUrl: String?,
    content: String?,
    url: String?
) {
    val verticalScrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize().verticalScroll(
                state = verticalScrollState,
                enabled = true
            )
            .padding(16.dp)
    ) {

        // Row for Image and Title
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            SubcomposeAsyncImage(
                model = imageUrl,
                contentDescription = "News Image",
                modifier = Modifier
                    .size(100.dp)
                    .padding(end = 12.dp),
                loading = {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp))
                    }
                },
                error = {
                    Icon(
                        imageVector = Icons.Filled.Face,
                        contentDescription = "Image Load Failed",
                        tint = Color.Gray,
                        modifier = Modifier.size(100.dp)
                    )
                }
            )

            Text(
                text = title ?: "No Title Available",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Description Row
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = description ?: "No Description Found",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Content Row
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = content ?: "No Content Available",
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // URL Row
        val context = LocalContext.current

        Row(modifier = Modifier.fillMaxWidth()) {
            ClickableText(
                text = AnnotatedString("Click for more details...\n${url ?: "No URL"}"),
                style = LocalTextStyle.current.copy(
                    color = Color.Blue,
                    fontSize = 14.sp,
                    textDecoration = TextDecoration.Underline
                ),
                onClick = {
                    url?.let {
                        val intent = Intent(Intent.ACTION_VIEW, it.toUri())
                        context.startActivity(intent)
                    }
                }
            )
        }
    }
}
