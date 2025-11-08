package com.example.freelancer.repository;

import com.example.freelancer.entity.Freelancer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FreelancerRepository extends JpaRepository<Freelancer, UUID> {
    Optional<Freelancer> findByUserId(UUID userId);
}
