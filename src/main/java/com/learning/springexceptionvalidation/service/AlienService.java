package com.learning.springexceptionvalidation.service;

import com.learning.springexceptionvalidation.entity.Alien;

import java.util.List;

public interface AlienService {

    Long saveAlien(Alien alien);
    Alien getAlienById(Long id);
    List<Alien> getAliens();
}
