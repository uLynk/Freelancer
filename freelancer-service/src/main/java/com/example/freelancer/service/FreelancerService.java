package com.example.freelancer.service;

import com.example.freelancer.entity.Freelancer;
import com.example.freelancer.repository.FreelancerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FreelancerService {

    private final FreelancerRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public List<Freelancer> findAll() {
        return repository.findAll();
    }

    public Freelancer findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Freelancer not found"));
    }

    public Freelancer create(Freelancer freelancer) {
        Freelancer saved = repository.save(freelancer);
        kafkaTemplate.send("freelancer-criado", saved);
        return saved;
    }

    public Freelancer update(UUID id, Freelancer data) {
        Freelancer existing = findById(id);
        existing.setDisplayName(data.getDisplayName());
        existing.setHeadline(data.getHeadline());
        existing.setBio(data.getBio());
        Freelancer updated = repository.save(existing);
        kafkaTemplate.send("freelancer-atualizado", updated);
        return updated;
    }

    public void delete(UUID id) {
        repository.deleteById(id);
        kafkaTemplate.send("freelancer-deletado", id);
    }
}
