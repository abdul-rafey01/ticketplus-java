package org.example.service;

import org.example.dao.AuditoriumDaoImpl;
import org.example.dao.MovieDaoImpl;
import org.example.dao.ShowDaoImpl;
import org.example.dto.ShowDto;
import org.example.entity.AuditoriumEntity;
import org.example.entity.MovieEntity;
import org.example.entity.ShowEntity;
import org.example.enums.ShowStatus;

import java.time.LocalDate;

public class ShowsServiceImpl implements ShowsService{
    @Override
    public void addShowO(Long audiId, Long movieId, ShowDto showDto) {
        ShowDaoImpl showDaoImpl = new ShowDaoImpl();
        AuditoriumDaoImpl auditoriumDao = new AuditoriumDaoImpl();
        MovieDaoImpl movieDao = new MovieDaoImpl();

        //MAPPING DTO to ENTITY
        ShowEntity showEntity = new ShowEntity();
        showEntity.setShowTime(LocalDate.now());
        showEntity.setEndTime(LocalDate.now());
        showEntity.setStatus(ShowStatus.OPEN);

        AuditoriumEntity auditoriumEntity = auditoriumDao.getAuditorium(1l);
        showEntity.setAuditorium(auditoriumEntity);//link audi to show

        MovieEntity movieEntity = movieDao.getMovie(1l);
        showEntity.setMovie(movieEntity);//link movie to show

        showDaoImpl.addShow(showEntity);//add show to table
    }
}