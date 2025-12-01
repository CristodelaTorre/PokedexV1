package com.example.pokedexv1.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.pokedexv1.R
import com.example.pokedexv1.model.PokemonDetails

class PokemonAdapter(private val pokemonList: MutableList<PokemonDetails>) :
    RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder>() {

    // Esta clase interna representa la vista de cada ítem en la lista.
    class PokemonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val pokemonImage: ImageView = itemView.findViewById(R.id.pokemon_image)
        val pokemonNumber: TextView = itemView.findViewById(R.id.pokemon_number)
        val pokemonName: TextView = itemView.findViewById(R.id.pokemon_name)
    }

    // Se llama cuando el RecyclerView necesita una nueva vista (ViewHolder).
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.pokemon_item, parent, false)
        return PokemonViewHolder(view)
    }

    // Se llama para mostrar los datos en una posición específica.
    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        val pokemon = pokemonList[position]

        holder.pokemonName.text = pokemon.name
        // Formateamos el ID para que tenga el formato #001, #025, etc.
        holder.pokemonNumber.text = String.format("#%03d", pokemon.id)

        // Usamos Glide para cargar la imagen desde la URL.
        Glide.with(holder.itemView.context)
            .load(pokemon.sprites.front_default)
            .into(holder.pokemonImage)
    }

    // Devuelve el número total de ítems en la lista.
    override fun getItemCount() = pokemonList.size

    // Función para actualizar la lista de Pokémon en el adaptador.
    fun updateData(newPokemonList: List<PokemonDetails>) {
        pokemonList.clear()
        pokemonList.addAll(newPokemonList)
        notifyDataSetChanged() // Notifica al RecyclerView que los datos han cambiado.
    }
}
