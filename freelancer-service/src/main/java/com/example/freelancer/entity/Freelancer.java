package com.example.freelancer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Entity
@Table(name = "freelancers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Freelancer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID userId;

    @Column(nullable = false)
    private String displayName;

    private String headline;
    private String bio;
    private Double hourlyRate;
    private String currency;
    private Boolean publicProfile = true;

    private Double ratingAvg = 0.0;
    private Integer ratingCount = 0;

    @OneToMany(mappedBy = "freelancer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Skill> skills = new ArrayList<>();
}
