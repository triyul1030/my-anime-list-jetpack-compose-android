package com.dicoding.jetpackcompose.myanimelist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dicoding.jetpackcompose.myanimelist.MyAnimeListApp
import com.dicoding.jetpackcompose.myanimelist.R
import com.dicoding.jetpackcompose.myanimelist.ui.theme.MyAnimeListTheme
import com.google.android.material.search.SearchBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Search(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.material3.SearchBar(
        query = query,
        onQueryChange = onQueryChange,
        onSearch = {},
        active = false,
        onActiveChange = {},
        leadingIcon ={
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = Color.Black
            )
        },
        placeholder = {
            Text(stringResource(id = R.string.search_anime))
        },
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
            .padding(2.dp)
            .fillMaxWidth()
            .heightIn(min = 40.dp)
    ) {
        
    }
}

@Preview(showBackground = true)
@Composable
fun SearchBarView() {
    MyAnimeListTheme {
        MyAnimeListApp()
    }
}