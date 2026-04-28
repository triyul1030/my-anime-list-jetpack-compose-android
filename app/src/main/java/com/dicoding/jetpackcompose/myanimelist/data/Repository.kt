package com.dicoding.jetpackcompose.myanimelist.data

import com.dicoding.jetpackcompose.myanimelist.model.Anime
import com.dicoding.jetpackcompose.myanimelist.model.AnimeData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class Repository {
    private val listAnime = mutableListOf<Anime>()

    init {
        if (listAnime.isEmpty()) {
            AnimeData.anime.forEach {
                listAnime.add(it)
            }
        }
    }

    fun getAllAnime(): Flow<List<Anime>> {
        return flowOf(listAnime)
    }

    fun getAnimeById(id: String): Anime {
        return listAnime.first {
            it.id == id
        }
    }

    fun searchAnime(query: String): Flow<List<Anime>> {
        return flowOf(listAnime.filter { it.name.contains(query, ignoreCase = true) })
    }

    fun getFavoriteAnime(): Flow<List<Anime>> {
        return flowOf(listAnime.filter { it.isFavorite })
    }

    fun updateFavoriteAnime(id: String, newValue: Boolean): Flow<Boolean> {
        val index = listAnime.indexOfFirst { it.id == id }
        val result = if (index >= 0) {
            val anime = listAnime[index]
            listAnime[index] = anime.copy(isFavorite = newValue)
            true
        } else {
            false
        }
        return flowOf(result)
    }

    companion object {
        @Volatile
        private var instance: Repository? = null

        fun getInstance(): Repository =
            instance ?: synchronized(this) {
                Repository().apply {
                    instance = this
                }
            }
    }
}