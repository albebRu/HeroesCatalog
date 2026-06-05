package com.example.heroescatalog.database.di

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.heroescatalog.database.HeroesDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> {
        AndroidSqliteDriver(
            schema = HeroesDatabase.Schema,
            context = androidContext(),
            name = "heroes.db"
        )
    }

    single {
        HeroesDatabase(driver = get<SqlDriver>())
    }
}
