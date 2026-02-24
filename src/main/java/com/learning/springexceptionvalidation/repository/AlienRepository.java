package com.learning.springexceptionvalidation.repository;

import com.learning.springexceptionvalidation.entity.Alien;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlienRepository extends JpaRepository<Alien, Long> {
}
