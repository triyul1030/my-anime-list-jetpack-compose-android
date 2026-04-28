package com.dicoding.jetpackcompose.myanimelist.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dicoding.jetpackcompose.myanimelist.data.Repository
import com.dicoding.jetpackcompose.myanimelist.ui.screen.detail.DetailViewModel
import com.dicoding.jetpackcompose.myanimelist.ui.screen.favorite.FavoriteViewModel
import com.dicoding.jetpackcompose.myanimelist.ui.screen.home.HomeViewModel

class ViewModelFactory(private val repository: Repository) : ViewModelProvider.NewInstanceFactory() {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(repository) as T
            }
            modelClass.isAssignableFrom(DetailViewModel::class.java) -> {
                DetailViewModel(repository) as T
            }
            modelClass.isAssignableFrom(FavoriteViewModel::class.java) -> {
                FavoriteViewModel(repository) as T
            }

            else -> throw IllegalArgumentException("Unknown ViewModel: " + modelClass.name)
        }
    }
}