package com.example.demo.service;

import com.example.demo.dto.MovieRequestDto;
import com.example.demo.dto.MovieResponseDto;
import com.example.demo.entity.Movie;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.MovieRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {
    private final MovieRepository movieRepository;

    @Override
    @Transactional
    public MovieResponseDto createMovie(MovieRequestDto req){
        movieRepository.findByImdbId(req.getImdbId()).ifPresent(e -> {
            throw new DuplicateResourceException("A movie with ImdbId " + req.getImdbId() + " already exists");
        });

        Movie movie = Movie.builder()
                .name(req.getName())
                .director(req.getDirector())
                .imdbId(req.getImdbId())
                .imdbRating(req.getImdbRating())
                .releaseDate(req.getReleaseDate())
                .genres(req.getGenres())
                .build();
        Movie saved = movieRepository.save(movie);
        return toResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public MovieResponseDto getMovieById(Long id){
        Movie movie =findMovieOrThrow(id);
        return toResponseDto(movie);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getAllMovies(){
        return movieRepository.findAll().stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> searchByName(String keyword){
        return movieRepository.findByNameContaining(keyword).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public void deleteMovie(Long id){
        Movie movie = findMovieOrThrow(id);
        movieRepository.delete(movie);
    }

    @Override
    @Transactional
    public MovieResponseDto updateMovie(Long id, MovieRequestDto request) {
        Movie movie = findMovieOrThrow(id);

        if (!movie.getImdbId().equals(request.getImdbId())) {
            movieRepository.findByImdbId(request.getImdbId()).ifPresent(e -> {
                throw new DuplicateResourceException(
                        "A book with ImdbId " + request.getImdbId() + " already exists");
            });
        }

        movie.setName(request.getName());
        movie.setDirector(request.getDirector());
        movie.setImdbId(request.getImdbId());
        movie.setReleaseDate(request.getReleaseDate());
        movie.setImdbRating(request.getImdbRating());
        movie.setGenres(request.getGenres());
        Movie updated = movieRepository.save(movie);
        return toResponseDto(updated);
    }

    private Movie findMovieOrThrow(Long id){
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie with id " + id + " not found"));
    }

    private MovieResponseDto toResponseDto(Movie movie){
        return MovieResponseDto.builder()
                .id(movie.getId())
                .name(movie.getName())
                .director(movie.getDirector())
                .imdbId(movie.getImdbId())
                .imdbRating(movie.getImdbRating())
                .releaseDate(movie.getReleaseDate())
                .genres(movie.getGenres())
                .build();
    }
}
