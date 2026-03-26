package com.example.reative_programmig.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reative_programmig.model.User;
import com.example.reative_programmig.services.UserService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserControllers {

    private final UserService service;


    @PostMapping
    public Mono<ResponseEntity<User>> save(@RequestBody User user) {
        return service.save(user)
                .map(ResponseEntity::ok);
    }
    

    @GetMapping("/{id}")
    public Mono<ResponseEntity<User>> findById(@PathVariable("id") String id) {
        return service.findById(id)
                        .map(ResponseEntity::ok)
                        .switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteById(@PathVariable("id") String id) {
        return service.deleteById(id)
                .thenReturn(ResponseEntity.<Void>noContent().build());
    }

 

    @GetMapping
    public Flux<User> findAll() {
        return service.findAll();
    }
    
}
