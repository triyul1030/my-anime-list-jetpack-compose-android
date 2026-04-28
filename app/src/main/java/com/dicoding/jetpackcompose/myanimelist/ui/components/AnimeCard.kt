package com.dicoding.jetpackcompose.myanimelist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.dicoding.jetpackcompose.myanimelist.MyAnimeListApp
import com.dicoding.jetpackcompose.myanimelist.ui.theme.MyAnimeListTheme

@Composable
fun AnimeCard(
    name: String,
    synopsis: String,
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier
        .padding(top = 8.dp)
        .fillMaxSize()
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = name,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .fillMaxWidth()
                .aspectRatio(0.8f)
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
        ) {
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.Black,
                modifier = Modifier.padding(
                    top = 8.dp,
                    start = 16.dp
                )
            )
            Text(
                text = synopsis,
                color = Color.Black,
                fontStyle = FontStyle.Italic,
                fontSize = 16.sp,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 16.dp,
                )
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun AnimeCardView() {
    MyAnimeListTheme {
        AnimeCard(
            name = "Coba",
            synopsis = "Coba",
            imageUrl = "https://cdn.myanimelist.net/images/anime/1806/126216l.jpg"
        )
    }
}