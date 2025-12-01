package com.example.pokedexv1.model

// Representa la respuesta principal cuando pedimos una lista de Pokémon
data class PokemonListResponse(
    val results: List<PokemonResult>
)

// Representa a un solo Pokémon en la lista inicial
data class PokemonResult(
    val name: String,
    val url: String
)

// Representa los detalles completos de un Pokémon
data class PokemonDetails(
    val id: Int,
    val name: String,
    val stats: List<PokemonStat>,
    val sprites: PokemonSprites
)

// Representa las estadísticas de un Pokémon
data class PokemonStat(
    val base_stat: Int,
    val stat: StatInfo
)

data class StatInfo(
    val name: String
)

// Representa las imágenes (sprites) de un Pokémon
data class PokemonSprites(
    val front_default: String
)

