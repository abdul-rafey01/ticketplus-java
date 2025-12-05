package org.example.service;

import org.example.dto.MovieDto;
import org.example.entity.MovieEntity;

import java.util.List;

public interface MovieService {
    void addMovie(MovieDto movieDto);
    MovieEntity getMovie(Long movieId);
    List<MovieEntity> getAllMovies();
}