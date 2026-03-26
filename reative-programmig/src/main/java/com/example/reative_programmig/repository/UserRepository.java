package com.example.reative_programmig.repository;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

import com.example.reative_programmig.model.User;

import reactor.core.publisher.Mono;

public interface UserRepository extends R2dbcRepository<User, String> {
    Mono<User> findByEmail(String email);
    
}
