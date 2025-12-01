package com.example.pokedexv1.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://pokeapi.co/api/v2/"

    // Creación de una instancia única (singleton) de Retrofit
    val instance: PokeApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Para convertir JSON a objetos Kotlin
            .build()

        retrofit.create(PokeApiService::class.java)
    }
}
