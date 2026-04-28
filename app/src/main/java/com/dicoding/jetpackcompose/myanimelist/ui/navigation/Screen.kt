package com.dicoding.jetpackcompose.myanimelist.ui.navigation

sealed class Screen(val route : String) {
    object Home : Screen("home")
    object Favorite : Screen("favorite")
    object Profile : Screen("profile")
    object DetailAnime : Screen("home/{id}") {
        fun createRoute(id: String) = "home/$id"
    }
}