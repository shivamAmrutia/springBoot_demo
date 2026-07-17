package com.example.demo.dto;


import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieResponseDto {
    private Long id;
    private String name;
    private String director;
    private double imdbRating;
    private String imdbId;
    private List<String> genres;
    private LocalDate releaseDate;
}
