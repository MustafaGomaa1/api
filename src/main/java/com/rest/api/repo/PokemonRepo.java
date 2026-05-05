package com.rest.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rest.api.model.Pokemon;

public interface PokemonRepo extends JpaRepository<Pokemon, Long> {

    // find all object has name "name" <-starting index and sort it
    // List<Pokemon> findByNameStartingWithOrderByAgeAsc(String name);
}
