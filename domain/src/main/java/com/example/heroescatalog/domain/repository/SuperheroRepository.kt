package com.example.heroescatalog.domain.repository

import com.example.heroescatalog.domain.model.Superhero
import kotlinx.coroutines.flow.Flow

interface SuperheroRepository {
    fun getHeroes(): Flow<List<Superhero>>
    fun getHeroesByPublisher(publisher: String): Flow<List<Superhero>>
    fun getHeroById(id: Int): Flow<Superhero?>
    suspend fun refreshHeroes()
    suspend fun toggleFavorite(id: Int, isFavorite: Boolean)
}
