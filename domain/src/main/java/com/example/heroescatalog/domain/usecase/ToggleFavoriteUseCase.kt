package com.example.heroescatalog.domain.usecase

import com.example.heroescatalog.domain.repository.SuperheroRepository

class ToggleFavoriteUseCase(private val repository: SuperheroRepository) {
    suspend operator fun invoke(id: Int, isFavorite: Boolean) {
        repository.toggleFavorite(id, isFavorite)
    }
}
