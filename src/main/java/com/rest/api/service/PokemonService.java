package com.rest.api.service;

import com.rest.api.dto.PokemonDto;
import com.rest.api.dto.PokemonGetAllResponse;

public interface PokemonService {
    PokemonDto createPokemon(PokemonDto pokemonDto);

    PokemonDto getPokemonById(Long PokemonId);

    PokemonGetAllResponse getAllPokemons(int pageNo, int pageSize);

    PokemonDto updatePokemonById(Long pokemonId, PokemonDto pokemon);

    String deletePokemonById(Long pokemonId);
}
