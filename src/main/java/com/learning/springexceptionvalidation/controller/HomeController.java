package com.learning.springexceptionvalidation.controller;

import com.learning.springexceptionvalidation.entity.Alien;
import com.learning.springexceptionvalidation.service.AlienService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HomeController {

    private final AlienService alienService;

    public HomeController(AlienService alienService) {
        this.alienService = alienService;
    }

    @GetMapping("/pingCheck")
    public ResponseEntity<?> pingCheck() {
        return ResponseEntity.status(HttpStatus.OK)
                .body("UP");
    }

    @PostMapping("/alien-create")
    public ResponseEntity<?> createAlien(@Valid @RequestBody Alien alien) {
        Long alienId = alienService.saveAlien(alien);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Alien Created Successfully : " + alienId);
    }

    @GetMapping("/alien/{id}")
    public ResponseEntity<Alien> getAlienById(@PathVariable Long id) {
        Alien alien = alienService.getAlienById(id);
        return ResponseEntity.ok(alien);
    }
}
