package com.example.demo.service;

import com.example.demo.dto.MovieRequestDto;
import com.example.demo.dto.MovieResponseDto;

import java.util.List;

public interface MovieService {
    MovieResponseDto createMovie(MovieRequestDto req);

    MovieResponseDto getMovieById(Long id);

    List<MovieResponseDto> getAllMovies();

    List<MovieResponseDto> searchByName(String keyword);

    void deleteMovie(Long id);

    MovieResponseDto updateMovie(Long id, MovieRequestDto req);

}
