package com.example.heroescatalog.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.example.heroescatalog.database.HeroesDatabase
import com.example.heroescatalog.database.SuperheroEntity
import com.example.heroescatalog.domain.model.Powerstats
import com.example.heroescatalog.domain.model.Superhero
import com.example.heroescatalog.domain.repository.SuperheroRepository
import com.example.heroescatalog.network.SuperheroApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class SuperheroRepositoryImpl(
    private val api: SuperheroApi,
    private val db: HeroesDatabase
) : SuperheroRepository {

    private val queries = db.superheroQueries

    override fun getHeroes(): Flow<List<Superhero>> {
        return queries.selectAll().asFlow().mapToList(Dispatchers.IO).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getHeroesByPublisher(publisher: String): Flow<List<Superhero>> {
        return queries.selectByPublisher(publisher).asFlow().mapToList(Dispatchers.IO).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getHeroById(id: Int): Flow<Superhero?> {
        return queries.selectById(id.toLong()).asFlow().mapToOneOrNull(Dispatchers.IO).map { it?.toDomain() }
    }

    override suspend fun refreshHeroes() = withContext(Dispatchers.IO) {
        // 1. Сначала всегда добавляем локальных героев в БД
        val localHeroes = listOf(
            SuperheroEntity(1L, "Batman", "Bruce Wayne", "DC Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/70-batman.jpg", "The Dark Knight", false, 100L, 26L, 27L, 50L, 47L, 100L),
            SuperheroEntity(2L, "Superman", "Clark Kent", "DC Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/644-superman.jpg", "Man of Steel", false, 94L, 100L, 100L, 100L, 100L, 64L),
            SuperheroEntity(3L, "Spider-Man", "Peter Parker", "Marvel Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/620-spider-man.jpg", "Friendly Neighborhood", false, 90L, 55L, 67L, 75L, 74L, 85L),
            SuperheroEntity(4L, "Iron Man", "Tony Stark", "Marvel Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/346-iron-man.jpg", "Genius, Billionaire...", false, 100L, 85L, 58L, 85L, 100L, 64L),
            SuperheroEntity(5L, "Spawn", "Al Simmons", "Image Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/623-spawn.jpg", "Hellspawn", false, 75L, 60L, 50L, 90L, 100L, 95L),
            SuperheroEntity(6L, "Wolverine", "Logan", "Marvel Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/717-wolverine.jpg", "Berserker rage", false, 63L, 32L, 50L, 100L, 89L, 100L),
            SuperheroEntity(7L, "Wonder Woman", "Diana Prince", "DC Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/720-wonder-woman.jpg", "Amazonian Princess", false, 88L, 100L, 79L, 100L, 100L, 100L),
            SuperheroEntity(8L, "Hulk", "Bruce Banner", "Marvel Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/332-hulk.jpg", "Strongest there is", false, 88L, 100L, 63L, 100L, 98L, 85L),
            SuperheroEntity(9L, "Deadpool", "Wade Wilson", "Marvel Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/213-deadpool.jpg", "Merc with a mouth", false, 69L, 32L, 50L, 100L, 100L, 100L),
            SuperheroEntity(10L, "Hellboy", "Anung Un Rama", "Dark Horse Comics", "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/lg/322-hellboy.jpg", "Right Hand of Doom", false, 63L, 53L, 23L, 85L, 100L, 75L)
        )

        queries.transaction {
            localHeroes.forEach { queries.insertSuperhero(it) }
        }

        // 2. Попытка фонового обновления из API (если упадет - не страшно, локальные данные останутся)
        try {
            val dtos = api.getAllHeroes()
            queries.transaction {
                dtos.forEach { dto ->
                    val existing = queries.selectById(dto.id.toLong()).executeAsOneOrNull()
                    queries.insertSuperhero(
                        SuperheroEntity(
                            id = dto.id.toLong(),
                            name = dto.name,
                            realName = dto.biography.fullName,
                            publisher = dto.biography.publisher ?: "Unknown",
                            imageUrl = dto.images.lg,
                            description = "N/A",
                            isFavorite = existing?.isFavorite ?: false,
                            intelligence = dto.powerstats.intelligence.toLong(),
                            strength = dto.powerstats.strength.toLong(),
                            speed = dto.powerstats.speed.toLong(),
                            durability = dto.powerstats.durability.toLong(),
                            power = dto.powerstats.power.toLong(),
                            combat = dto.powerstats.combat.toLong()
                        )
                    )
                }
            }
        } catch (e: Exception) {
            // Ошибка игнорируется, так как локальные герои уже в БД
        }
    }

    override suspend fun toggleFavorite(id: Int, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        queries.updateFavorite(isFavorite, id.toLong())
    }

    private fun SuperheroEntity.toDomain(): Superhero {
        return Superhero(
            id = id.toInt(),
            name = name,
            realName = realName,
            publisher = publisher,
            imageUrl = imageUrl,
            description = description,
            isFavorite = isFavorite,
            powerstats = Powerstats(
                intelligence = intelligence.toInt(),
                strength = strength.toInt(),
                speed = speed.toInt(),
                durability = durability.toInt(),
                power = power.toInt(),
                combat = combat.toInt()
            )
        )
    }
}
