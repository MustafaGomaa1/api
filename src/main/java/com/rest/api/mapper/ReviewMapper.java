package com.rest.api.mapper;

import com.rest.api.dto.ReviewDto;
import com.rest.api.model.Review;

public class ReviewMapper {
    public static Review mapToReview(ReviewDto dto) {
        return Review
                .builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .content(dto.getContent())
                .stars(dto.getStars())
                .pokemon(dto.getPokemon())
                .build();
    }

    public static ReviewDto mapToDto(Review dto) {
        return ReviewDto
                .builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .content(dto.getContent())
                .stars(dto.getStars())
                .pokemon(dto.getPokemon())
                .build();
    }
}
