package com.example.pokedexv1.network

import com.example.pokedexv1.model.PokemonDetails
import com.example.pokedexv1.model.PokemonListResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url

interface PokeApiService {

    // Obtiene la lista de los primeros 20 Pokémon de la primera generación
    @GET("pokemon?limit=20&offset=0")
    suspend fun getPokemonList(): Response<PokemonListResponse>

    // Obtiene los detalles de un Pokémon específico usando su nombre
    // Se usa @Path para reemplazar {name} en la URL con el valor del parámetro
    @GET("pokemon/{name}")
    suspend fun getPokemonDetails(@Path("name") name: String): Response<PokemonDetails>
}
