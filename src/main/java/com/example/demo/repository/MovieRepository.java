package com.example.demo.repository;

import com.example.demo.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Optional<Movie> findByImdbId(String imdbId);

    List<Movie> findByNameContaining(String keyword);

    List<Movie> findByDirector(String director);

    List<Movie> findByImdbRatingBetween(Double max, Double min);

}
