package org.example.service;

import org.example.dto.ShowDto;
import org.example.entity.AuditoriumEntity;

public interface ShowsService {
    void addShowO(Long audiId, Long movieId, ShowDto showDto);
}