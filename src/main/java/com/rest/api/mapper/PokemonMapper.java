package com.rest.api.mapper;

import com.rest.api.dto.PokemonDto;
import com.rest.api.model.Pokemon;

public class PokemonMapper {

    public static Pokemon mapToPokemon(PokemonDto dto) {
        return Pokemon.builder()
                .id(dto.getId())
                .name(dto.getName())
                .type(dto.getType())
                .reviews(dto.getReviews())
                .build();
    }

    public static PokemonDto mapToDto(Pokemon dto) {
        return PokemonDto.builder()
                .id(dto.getId())
                .name(dto.getName())
                .type(dto.getType())
                .reviews(dto.getReviews())
                .build();
    }
}
