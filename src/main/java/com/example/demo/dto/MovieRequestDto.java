package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieRequestDto {
    @NotBlank(message="Name is required")
    @Size(max = 200, message = "Name must not be more than 200 characters")
    private String name;

    @NotBlank(message="Director is required")
    @Size(max = 100, message = "Name must not be more than 100 characters")
    private String director;

    @DecimalMin(value = "1.0", message = "IMDb rating must be at least 1.0")
    @DecimalMax(value = "10.0", message = "IMDb rating cannot be higher than 10.0")
    private Double imdbRating;

    @NotBlank
    @Pattern(regexp = "^tt\\d{7,8}$", message = "Invalid IMDb ID format (must look like tt1234567)")
    private String imdbId;

    @NotEmpty(message = "Movie must have at least one genre")
    private List<String> genres;

    @PastOrPresent(message="Release Date cannot be in future")
    private LocalDate releaseDate;
}
