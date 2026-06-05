package com.example.heroescatalog.feature_details.presentation

import com.example.heroescatalog.domain.model.Superhero

data class DetailsState(
    val hero: Superhero? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
