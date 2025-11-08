package com.example.freelancer.controller;

import com.example.freelancer.entity.Freelancer;
import com.example.freelancer.service.FreelancerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/freelancers")
@RequiredArgsConstructor
public class FreelancerController {

    private final FreelancerService service;

    @GetMapping
    public List<Freelancer> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Freelancer getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Freelancer> create(@RequestBody Freelancer freelancer) {
        Freelancer created = service.create(freelancer);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    public Freelancer update(@PathVariable UUID id, @RequestBody Freelancer freelancer) {
        return service.update(id, freelancer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
