package com.example.heroescatalog.domain.di

import com.example.heroescatalog.domain.usecase.GetHeroByIdUseCase
import com.example.heroescatalog.domain.usecase.GetHeroesUseCase
import com.example.heroescatalog.domain.usecase.RefreshHeroesUseCase
import com.example.heroescatalog.domain.usecase.ToggleFavoriteUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetHeroesUseCase(get()) }
    factory { GetHeroByIdUseCase(get()) }
    factory { RefreshHeroesUseCase(get()) }
    factory { ToggleFavoriteUseCase(get()) }
}
