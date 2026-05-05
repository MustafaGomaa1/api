package com.rest.api.dto;

import com.rest.api.model.Pokemon;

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

public class ReviewDto {
    private Long id;
    private String title;
    private String content;
    private int stars;
    private Pokemon pokemon;
}
