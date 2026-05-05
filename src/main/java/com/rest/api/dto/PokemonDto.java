package com.rest.api.dto;

import java.util.List;

import com.rest.api.model.Review;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PokemonDto {

    private Long id;
    private String name;
    private String type;
    private List<Review> reviews;
}
