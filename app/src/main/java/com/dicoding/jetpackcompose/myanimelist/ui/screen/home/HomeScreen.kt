package com.dicoding.jetpackcompose.myanimelist.ui.screen.home

import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.dicoding.jetpackcompose.myanimelist.ui.components.Search

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(
        factory = ViewModelFactory(Injection.provideRepository())
    ),
    navigateToDetail: (String) -> Unit
) {
    val query by viewModel.query
    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { state ->
        when (state) {
            is UiState.Loading -> {
                viewModel.getAllAnime()
            }
            is UiState.Success -> {
                HomeContent(
                    query = query,
                    onQueryChange = viewModel::searchAnime,
                    listAnime = state.data,
                    modifier = modifier,
                    navigateToDetail = navigateToDetail
                )
            }
            is UiState.Error -> {}
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeContent(
    query: String,
    onQueryChange: (String) -> Unit,
    listAnime: List<Anime>,
    modifier: Modifier = Modifier,
    navigateToDetail: (String) -> Unit
) {
    val listState = rememberLazyListState()
    Scaffold(
        modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        topBar = {
            Search(
                query = query,
                onQueryChange = onQueryChange
            )
        },
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(bottom = 16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (listAnime.isEmpty()) {
                item { 
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(id = R.string.data_not_found),
                            fontSize = 20.sp
                        )
                    }
                }
            } else {
                items(listAnime, key = {it.id}) { data ->
                    AnimeCard(
                        name = data.name,
                        synopsis = data.synopsis,
                        imageUrl = data.imageUrl,
                        modifier = Modifier
                            .clickable {
                                navigateToDetail(data.id)
                            }
                            .animateItemPlacement(tween(durationMillis = 200))
                    )
                }
            }
        }
    }
}
