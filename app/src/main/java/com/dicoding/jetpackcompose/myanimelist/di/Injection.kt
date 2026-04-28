package com.dicoding.jetpackcompose.myanimelist.di

import com.dicoding.jetpackcompose.myanimelist.data.Repository

object Injection {
    fun provideRepository(): Repository {
        return Repository.getInstance()
    }
}