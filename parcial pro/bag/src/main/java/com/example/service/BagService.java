package com.example.service;

import com.example.model.Bag;
import com.example.repository.BagRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BagService {

    private final BagRepository bagRepository;

    public BagService(BagRepository bagRepository) {
        this.bagRepository = bagRepository;
    }

    public Flux<Bag> findAll() {
        return bagRepository.findAll();
    }

    public Mono<Bag> findById(Long id) {
        return bagRepository.findById(id);
    }

    public Mono<Bag> save(Bag bag) {
        return bagRepository.save(bag);
    }

    public Mono<Bag> update(Long id, Bag bag) {
        return bagRepository.findById(id)
                .flatMap(existingBag -> {
                    Bag updatedBag = new Bag(id, bag.getName());
                    return bagRepository.save(updatedBag);
                });
    }

    public Mono<Void> delete(Long id) {
        return bagRepository.deleteById(id);
    }
}