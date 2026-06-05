package com.example.heroescatalog.feature_list.presentation

import com.example.heroescatalog.domain.model.Superhero

data class ListState(
    val heroes: List<Superhero> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedPublisher: String = "All"
)
