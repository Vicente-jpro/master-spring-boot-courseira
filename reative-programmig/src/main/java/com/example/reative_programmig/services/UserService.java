package com.example.reative_programmig.services;

import org.springframework.stereotype.Service;

import com.example.reative_programmig.exceptions.EmailUniquenessException;
import com.example.reative_programmig.model.User;
import com.example.reative_programmig.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository repository;

    public Mono<User> save(User user) {
        return repository.findByEmail(user.email())
            .flatMap(existing -> Mono.<User>error(new EmailUniquenessException("Email already exists: " + user.email())))
            .switchIfEmpty(repository.save(user));
    }

    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    public Mono<User> findById(String id) {
        return repository.findById(id);
    }

    public Flux<User> findAll() {
        return repository.findAll()
                .onBackpressureBuffer();
    }
}
