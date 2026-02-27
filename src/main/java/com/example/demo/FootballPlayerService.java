package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FootballPlayerService {

    private final FootballPlayerRepository repository;

    public FootballPlayerService(FootballPlayerRepository repository) {
        this.repository = repository;
    }

    public List<FootballPlayer> getAll() {
        return repository.findAll();
    }

    public FootballPlayer add(FootballPlayer player) {
        return repository.save(player);
    }

    public FootballPlayer update(Long id, FootballPlayer updated) {
        FootballPlayer existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        existing.setName(updated.getName());
        existing.setClub(updated.getClub());
        existing.setPosition(updated.getPosition());
        existing.setAge(updated.getAge());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}