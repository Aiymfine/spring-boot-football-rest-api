package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/players")
public class FootballPlayerRestController {

    private final FootballPlayerService service;

    public FootballPlayerRestController(FootballPlayerService service) {
        this.service = service;
    }

    @GetMapping
    public List<FootballPlayer> getAll() {
        return service.getAll();
    }

    @PostMapping
    public FootballPlayer add(@RequestBody FootballPlayer player) {
        return service.add(player);
    }

    @PutMapping("/{id}")
    public FootballPlayer update(@PathVariable Long id, @RequestBody FootballPlayer player) {
        return service.update(id, player);
    }

    // Added by myself - DELETE method
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Player with id " + id + " deleted successfully");
    }
}