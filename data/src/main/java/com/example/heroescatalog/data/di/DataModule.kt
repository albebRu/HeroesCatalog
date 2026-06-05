package com.example.heroescatalog.data.di

import com.example.heroescatalog.data.repository.SuperheroRepositoryImpl
import com.example.heroescatalog.domain.repository.SuperheroRepository
import org.koin.dsl.module

val dataModule = module {
    single<SuperheroRepository> {
        SuperheroRepositoryImpl(get(), get())
    }
}
