package com.example.heroescatalog.domain.usecase

import com.example.heroescatalog.domain.model.Superhero
import com.example.heroescatalog.domain.repository.SuperheroRepository
import kotlinx.coroutines.flow.Flow

class GetHeroByIdUseCase(private val repository: SuperheroRepository) {
    operator fun invoke(id: Int): Flow<Superhero?> {
        return repository.getHeroById(id)
    }
}
