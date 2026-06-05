package com.example.heroescatalog.domain.usecase

import com.example.heroescatalog.domain.model.Superhero
import com.example.heroescatalog.domain.repository.SuperheroRepository
import kotlinx.coroutines.flow.Flow

class GetHeroesUseCase(private val repository: SuperheroRepository) {
    operator fun invoke(publisher: String? = null): Flow<List<Superhero>> {
        return if (publisher == null || publisher == "All") {
            repository.getHeroes()
        } else {
            repository.getHeroesByPublisher(publisher)
        }
    }
}
