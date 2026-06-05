package com.example.heroescatalog

import android.app.Application
import com.example.heroescatalog.data.di.dataModule
import com.example.heroescatalog.database.di.databaseModule
import com.example.heroescatalog.domain.di.domainModule
import com.example.heroescatalog.feature_details.di.detailsModule
import com.example.heroescatalog.feature_list.di.listModule
import com.example.heroescatalog.network.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class HeroesApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@HeroesApplication)
            modules(
                networkModule,
                databaseModule,
                dataModule,
                domainModule,
                listModule,
                detailsModule
            )
        }
    }
}
