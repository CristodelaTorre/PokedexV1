package com.example.pokedexv1

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pokedexv1.adapter.PokemonAdapter
import com.example.pokedexv1.model.PokemonDetails
import com.example.pokedexv1.network.RetrofitClient
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var pokemonAdapter: PokemonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Obtener referencias a las vistas del layout
        recyclerView = findViewById(R.id.recycler_view)
        progressBar = findViewById(R.id.progress_bar)

        // 2. Configurar el RecyclerView
        setupRecyclerView()

        // 3. Cargar los datos de los Pokémon
        loadPokemonData()
    }

    private fun setupRecyclerView() {
        // Inicializamos el adaptador con una lista vacía
        pokemonAdapter = PokemonAdapter(mutableListOf())
        recyclerView.adapter = pokemonAdapter
        // Usamos un LinearLayoutManager para mostrar los ítems en una lista vertical
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun loadPokemonData() {
        // Mostramos la barra de progreso
        progressBar.visibility = View.VISIBLE

        // Lanzamos una corrutina para hacer la llamada a la API en segundo plano
        lifecycleScope.launch {
            try {
                // Obtenemos la lista inicial de Pokémon
                val response = RetrofitClient.instance.getPokemonList()
                if (response.isSuccessful) {
                    val pokemonResults = response.body()?.results ?: emptyList()
                    val pokemonDetailsList = mutableListOf<PokemonDetails>()

                    // Para cada Pokémon en la lista, obtenemos sus detalles
                    for (result in pokemonResults) {
                        val detailsResponse = RetrofitClient.instance.getPokemonDetails(result.name)
                        if (detailsResponse.isSuccessful) {
                            detailsResponse.body()?.let { details ->
                                pokemonDetailsList.add(details)
                            }
                        }
                    }
                    // Actualizamos la UI en el hilo principal
                    runOnUiThread {
                        pokemonAdapter.updateData(pokemonDetailsList)
                        progressBar.visibility = View.GONE // Ocultamos la barra de progreso
                    }
                }
            } catch (e: Exception) {
                // Manejo de errores (por ejemplo, si no hay conexión a internet)
                e.printStackTrace()
                runOnUiThread {
                    progressBar.visibility = View.GONE
                    // Aquí podrías mostrar un mensaje de error al usuario
                }
            }
        }
    }
}
