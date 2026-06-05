package com.example.heroescatalog.network

import com.example.heroescatalog.network.model.SuperheroDto
import retrofit2.http.GET

interface SuperheroApi {
    @GET("all.json")
    suspend fun getAllHeroes(): List<SuperheroDto>

    companion object {
        const val BASE_URL = "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/"
    }
}
