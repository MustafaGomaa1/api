package com.rest.api.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rest.api.model.Review;

public interface ReviewRepo extends JpaRepository<Review, Long> {
    List<Review> findByPokemonId(Long id);
}
