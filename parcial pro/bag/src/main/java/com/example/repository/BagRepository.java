package com.example.repository;

import com.example.model.Bag;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface BagRepository extends R2dbcRepository<Bag, Long> {
    Mono<Bag> findByName(String name);
}