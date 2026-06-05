package com.example.heroescatalog.network.model

import com.google.gson.annotations.SerializedName

data class SuperheroDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("biography") val biography: BiographyDto,
    @SerializedName("images") val images: ImagesDto,
    @SerializedName("powerstats") val powerstats: PowerstatsDto
)

data class BiographyDto(
    @SerializedName("fullName") val fullName: String,
    @SerializedName("publisher") val publisher: String?
)

data class ImagesDto(
    @SerializedName("lg") val lg: String
)

data class PowerstatsDto(
    @SerializedName("intelligence") val intelligence: Int,
    @SerializedName("strength") val strength: Int,
    @SerializedName("speed") val speed: Int,
    @SerializedName("durability") val durability: Int,
    @SerializedName("power") val power: Int,
    @SerializedName("combat") val combat: Int
)
