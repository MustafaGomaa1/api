package com.rest.api.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rest.api.dto.ReviewDto;
import com.rest.api.error.PokemonNotFound;
import com.rest.api.mapper.ReviewMapper;
import com.rest.api.model.Pokemon;
import com.rest.api.repo.PokemonRepo;
import com.rest.api.repo.ReviewRepo;
import com.rest.api.service.ReviewService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private PokemonRepo pokemonRepo;
    @Autowired
    private ReviewRepo reviewRepo;

    @Override
    public ReviewDto createReview(Long pokemonId, ReviewDto reviewDto) {
        Pokemon pokemon = pokemonRepo.findById(pokemonId).orElseThrow(() -> new PokemonNotFound("Not Found"));
        reviewDto.setPokemon(pokemon);
        reviewRepo.save(ReviewMapper.mapToReview(reviewDto));
        pokemon.getReviews().add(ReviewMapper.mapToReview(reviewDto));
        pokemonRepo.save(pokemon);
        return reviewDto;
    }

    @Override
    public List<ReviewDto> getReviewsByPokemonId(Long id) {
        return reviewRepo.findByPokemonId(id).stream().map(review -> ReviewMapper.mapToDto(review)).toList();
    }

    @Override
    public ReviewDto getReviewById(Long id) {
        return ReviewMapper.mapToDto(reviewRepo.findById(id).orElseThrow());
    }

    @Override
    public void updateReview(ReviewDto reviewDto) {
        reviewRepo.save(ReviewMapper.mapToReview(reviewDto));
    }

    @Override
    public void deleteReviewById(Long id) {
        reviewRepo.deleteById(id);
    }

}
