package org.example.dao;

import org.example.entity.ShowEntity;

public interface ShowDao {
    void addShow(ShowEntity showEntity);
    ShowEntity getShow(Long audiId);
    void updateShow(Long audiId);
    void deleteShow(Long audiId);
}