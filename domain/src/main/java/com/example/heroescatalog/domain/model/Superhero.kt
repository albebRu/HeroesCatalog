package com.example.heroescatalog.domain.model

data class Superhero(
    val id: Int,
    val name: String,
    val realName: String,
    val publisher: String,
    val imageUrl: String,
    val description: String,
    val isFavorite: Boolean,
    val powerstats: Powerstats
)

data class Powerstats(
    val intelligence: Int,
    val strength: Int,
    val speed: Int,
    val durability: Int,
    val power: Int,
    val combat: Int
)
