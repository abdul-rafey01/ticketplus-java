package org.example.dao;

import org.example.entity.MovieEntity;
import org.example.enums.MovieStatus;

import java.util.List;

public interface MovieDao {
    void addMovie(MovieEntity movieEntity);
    List<MovieEntity> getMovieByStatus(MovieStatus status);
    MovieEntity getMovieByTitle(String title);
}