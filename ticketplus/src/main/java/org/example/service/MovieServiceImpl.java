package org.example.service;

import org.example.dao.MovieDaoImpl;
import org.example.dto.MovieDto;
import org.example.entity.MovieEntity;
import org.example.enums.CertificateType;
import org.example.enums.MovieStatus;

import java.util.List;

public class MovieServiceImpl implements MovieService{

    private MovieDaoImpl movieDao = new MovieDaoImpl();
    @Override
    public void addMovie(MovieDto movieDto) {

        //convert MovieDTO to MovieEntity
        MovieEntity movieEntity = new MovieEntity();
        //mapping movieDto to MovieEntity
        movieEntity.setTitle(movieDto.getTitle());
        movieEntity.setCertification(movieDto.getCertification());
        movieEntity.setLanguage(movieDto.getLanguage());
        movieEntity.setDuration(movieDto.getDuration());
        movieEntity.setStatus(movieDto.getStatus());
        movieEntity.setCreatedBy(movieDto.getCreatedBy());

        movieDao.addMovie(movieEntity);
    }

    @Override
    public MovieEntity getMovie(Long movieId) {
        return null;
    }

    @Override
    public List<MovieEntity> getAllMovies() {
        return null;
    }
}