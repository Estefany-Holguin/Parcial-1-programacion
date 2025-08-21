package com.example.model;

import org.springframework.data.annotation.Id;

public class Bag {

    @Id
    private Long id;
    private String name;

    // Constructor por defecto para R2DBC
    public Bag() {
    }

    // Constructor para crear instancias
    public Bag(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}