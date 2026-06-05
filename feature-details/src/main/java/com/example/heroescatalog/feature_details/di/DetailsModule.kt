package com.example.heroescatalog.feature_details.di

import com.example.heroescatalog.feature_details.presentation.DetailsViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val detailsModule = module {
    viewModel { (heroId: Int) ->
        DetailsViewModel(get(), get(), heroId)
    }
}
