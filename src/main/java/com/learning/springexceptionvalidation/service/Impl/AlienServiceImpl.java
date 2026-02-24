package com.learning.springexceptionvalidation.service.Impl;

import com.learning.springexceptionvalidation.entity.Alien;
import com.learning.springexceptionvalidation.exception.AlienNotFoundException;
import com.learning.springexceptionvalidation.repository.AlienRepository;
import com.learning.springexceptionvalidation.service.AlienService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AlienServiceImpl implements AlienService {

    private static final Logger log = LoggerFactory.getLogger(AlienServiceImpl.class);

    private final AlienRepository alienRepository;

    public AlienServiceImpl(AlienRepository alienRepository) {
        this.alienRepository = alienRepository;
    }
    @Override
    public Long saveAlien(Alien alien) {
        Alien savedAlien = alienRepository.save(alien);
        log.info("Service: Alien Saved Successfully with Id - {}",savedAlien.getId());
        return savedAlien.getId();
    }

    @Override
    public Alien getAlienById(Long id) {
        Alien alien = alienRepository.findById(id).orElseThrow(() -> new AlienNotFoundException());
        log.info("Service: getAlienById - {}", alien);
        return alien;
    }

    @Override
    public List<Alien> getAliens() {
        return List.of();
    }
}
