package com.rest.api.service;

import java.util.List;

import com.rest.api.dto.ReviewDto;

public interface ReviewService {
    ReviewDto createReview(Long pokemonId, ReviewDto reviewDto);

    List<ReviewDto> getReviewsByPokemonId(Long id);

    ReviewDto getReviewById(Long id);

    void updateReview(ReviewDto reviewDto);

    void deleteReviewById(Long id);
}
