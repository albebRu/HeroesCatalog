package com.example.heroescatalog.feature_list.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.heroescatalog.domain.usecase.GetHeroesUseCase
import com.example.heroescatalog.domain.usecase.RefreshHeroesUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ListViewModel(
    private val getHeroesUseCase: GetHeroesUseCase,
    private val refreshHeroesUseCase: RefreshHeroesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ListState())
    val state: StateFlow<ListState> = _state.asStateFlow()

    init {
        observeHeroes()
        refresh()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observeHeroes() {
        viewModelScope.launch {
            _state.map { it.selectedPublisher }
                .distinctUntilChanged()
                .flatMapLatest { publisher ->
                    getHeroesUseCase(publisher)
                }
                .collect { heroes ->
                    _state.update { it.copy(heroes = heroes) }
                }
        }
    }

    fun onPublisherSelected(publisher: String) {
        _state.update { it.copy(selectedPublisher = publisher) }
    }

    fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                refreshHeroesUseCase()
                _state.update { it.copy(isLoading = false) }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}
