package com.learning.springexceptionvalidation.repository;

import com.learning.springexceptionvalidation.entity.Alien;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlienRepository extends JpaRepository<Alien, Long> {

    Optional<Alien> findAliensByAge(String age);
}
