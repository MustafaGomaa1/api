package com.rest.api.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.rest.api.dto.PokemonDto;
import com.rest.api.dto.PokemonGetAllResponse;
import com.rest.api.error.PokemonNotFound;
import com.rest.api.mapper.PokemonMapper;
import com.rest.api.model.Pokemon;
import com.rest.api.repo.PokemonRepo;
import com.rest.api.service.PokemonService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PokemonServiceImpl implements PokemonService {

    @Autowired
    private PokemonRepo pokemonRepo;

    @Override
    public PokemonDto createPokemon(PokemonDto pokemonDto) {
        Pokemon pokemon = PokemonMapper.mapToPokemon(pokemonDto);
        pokemonRepo.save(pokemon);
        return PokemonMapper.mapToDto(pokemon);
    }

    @Override
    public PokemonDto getPokemonById(Long PokemonId) {
        return PokemonMapper
                .mapToDto(pokemonRepo.findById(PokemonId).orElseThrow(() -> new PokemonNotFound("Pokemon Not Found")));
    }

    @Override
    public PokemonGetAllResponse getAllPokemons(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<Pokemon> pokemons = pokemonRepo.findAll(pageable);
        List<PokemonDto> list = pokemons.getContent().stream().map(pokemon -> PokemonMapper.mapToDto(pokemon))
                .collect(Collectors.toList());
        PokemonGetAllResponse pokemonGetAllResponse = new PokemonGetAllResponse();
        pokemonGetAllResponse.setContent(list);
        pokemonGetAllResponse.setPageNo(pokemons.getNumber());
        pokemonGetAllResponse.setPageSize(pokemons.getSize());
        pokemonGetAllResponse.setTotalElement(pokemons.getTotalElements());
        pokemonGetAllResponse.setTotalPages(pokemons.getTotalPages());
        pokemonGetAllResponse.setLast(pokemons.isLast());
        return pokemonGetAllResponse;
    }

    @Override
    public PokemonDto updatePokemonById(Long pokemonId, PokemonDto pokemonDto) {
        Pokemon pokemon = pokemonRepo.findById(pokemonId).orElseThrow(() -> new PokemonNotFound("Pokemon Not Found"));
        pokemon.setId(pokemonId);
        pokemon.setName(pokemonDto.getName());
        pokemon.setType(pokemonDto.getType());
        pokemonRepo.save(pokemon);
        return PokemonMapper.mapToDto(pokemon);
    }

    @Override
    public String deletePokemonById(Long pokemonId) {
        pokemonRepo.deleteById(pokemonId);
        return "Pokemon Deleted";
    }

}
