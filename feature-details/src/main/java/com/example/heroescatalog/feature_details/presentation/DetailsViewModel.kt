package com.example.heroescatalog.feature_details.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.heroescatalog.domain.usecase.GetHeroByIdUseCase
import com.example.heroescatalog.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val getHeroByIdUseCase: GetHeroByIdUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val heroId: Int
) : ViewModel() {

    private val _state = MutableStateFlow(DetailsState())
    val state: StateFlow<DetailsState> = _state.asStateFlow()

    init {
        loadHero()
    }

    private fun loadHero() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            getHeroByIdUseCase(heroId).collect { hero ->
                _state.update { it.copy(hero = hero, isLoading = false) }
            }
        }
    }

    fun onFavoriteClick() {
        val currentHero = _state.value.hero ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(currentHero.id, !currentHero.isFavorite)
        }
    }
}
