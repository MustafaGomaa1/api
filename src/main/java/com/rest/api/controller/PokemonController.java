package com.rest.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.rest.api.dto.PokemonDto;
import com.rest.api.dto.PokemonGetAllResponse;
import com.rest.api.service.PokemonService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class PokemonController {

    @Autowired
    private PokemonService pokemonService;

    @GetMapping("pokemons")
    public ResponseEntity<PokemonGetAllResponse> getPokemons(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize) {
        PokemonGetAllResponse pokemons = pokemonService.getAllPokemons(pageNo, pageSize);
        return ResponseEntity.ok(pokemons);
    }

    @PostMapping("/pokemon/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<PokemonDto> createPokemon(@RequestBody PokemonDto pokemonDto) {
        pokemonService.createPokemon(pokemonDto);
        return new ResponseEntity<>(pokemonDto, HttpStatus.CREATED);
    }

    @GetMapping("pokemon/get/{id}")
    public ResponseEntity<PokemonDto> getPokemonById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(pokemonService.getPokemonById(id));
    }

    @PutMapping("pokemon/{id}")
    public ResponseEntity<PokemonDto> UpdatePokemon(@PathVariable("id") Long id, @RequestBody PokemonDto pokemonDto) {
        return ResponseEntity.ok(pokemonService.updatePokemonById(id, pokemonDto));
    }

    @DeleteMapping("pokemon/delete/{id}")
    public ResponseEntity<String> deletePokemon(@PathVariable("id") Long id) {
        System.out.println(id);
        return ResponseEntity.ok(pokemonService.deletePokemonById(id));
    }
}
