package com.learning.springexceptionvalidation.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Entity
@Table(name = "ALIEN")
@Getter
@Service
@AllArgsConstructor
@NoArgsConstructor
public class Alien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "NAME", unique = true, nullable = false, updatable = false)
    private String name;
    @Column(name = "AGE")
    @NotEmpty(message = "Age is mandatory")
    private String age;


}
