package com.example.heroescatalog.feature_list.di

import com.example.heroescatalog.feature_list.presentation.ListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val listModule = module {
    viewModel { ListViewModel(get(), get()) }
}
