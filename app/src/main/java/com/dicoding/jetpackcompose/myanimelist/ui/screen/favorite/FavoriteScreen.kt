package com.dicoding.jetpackcompose.myanimelist.ui.screen.favorite

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dicoding.jetpackcompose.myanimelist.R
import com.dicoding.jetpackcompose.myanimelist.di.Injection
import com.dicoding.jetpackcompose.myanimelist.model.Anime
import com.dicoding.jetpackcompose.myanimelist.ui.ViewModelFactory
import com.dicoding.jetpackcompose.myanimelist.ui.common.UiState
import com.dicoding.jetpackcompose.myanimelist.ui.components.AnimeCard

@Composable
fun FavoriteScreen(
    modifier: Modifier = Modifier,
    viewModel: FavoriteViewModel = viewModel(
        factory = ViewModelFactory(Injection.provideRepository())
    ),
    navigateToDetail: (String) -> Unit
) {
    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { state ->
        when (state) {
            is UiState.Loading -> {
                viewModel.getFavoriteAnime()
            }
            is UiState.Success -> {
                FavoriteContent(
                    listAnime = state.data,
                    modifier = modifier,
                    navigateToDetail = navigateToDetail
                )
            }
            is UiState.Error -> {}
        }
    }
}

@Composable
fun FavoriteContent(
    listAnime: List<Anime>,
    modifier: Modifier = Modifier,
    navigateToDetail: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        modifier = modifier
    ) {
        if (listAnime.isEmpty()) {
            item {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(id = R.string.data_not_found),
                        fontSize = 30.sp
                    )
                }
            }
        } else {
            items(listAnime) {data ->
                AnimeCard(name = data.name,
                    synopsis = data.synopsis,
                    imageUrl = data.imageUrl,
                    modifier = Modifier.clickable {
                        navigateToDetail(data.id)
                    }
                )
            }
        }
    }
}
