package com.example.heroescatalog.domain.usecase

import com.example.heroescatalog.domain.repository.SuperheroRepository

class RefreshHeroesUseCase(private val repository: SuperheroRepository) {
    suspend operator fun invoke() {
        repository.refreshHeroes()
    }
}
