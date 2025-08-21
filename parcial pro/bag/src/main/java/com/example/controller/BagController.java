package com.example.controller;

import com.example.model.Bag;
import com.example.service.BagService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
        import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/bags")
public class BagController {

    private final BagService bagService;

    public BagController(BagService bagService) {
        this.bagService = bagService;
    }

    @GetMapping
    public Flux<Bag> getAllBags() {
        return bagService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Bag> getBagById(@PathVariable Long id) {
        return bagService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Bag> createBag(@RequestBody Bag bag) {
        return bagService.save(bag);
    }

    @PutMapping("/{id}")
    public Mono<Bag> updateBag(@PathVariable Long id, @RequestBody Bag bag) {
        return bagService.update(id, bag);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteBag(@PathVariable Long id) {
        return bagService.delete(id);
    }
}
