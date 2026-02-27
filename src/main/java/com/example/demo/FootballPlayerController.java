package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FootballPlayerController {

    private final FootballPlayerService service;

    public FootballPlayerController(FootballPlayerService service) {
        this.service = service;
    }

    @GetMapping("/players")
    public String players(Model model) {
        model.addAttribute("players", service.getAll());
        model.addAttribute("newPlayer", new FootballPlayer());
        return "players";
    }

    @PostMapping("/players/add")
    public String addPlayer(@ModelAttribute FootballPlayer player) {
        service.add(player);
        return "redirect:/players";
    }
}
