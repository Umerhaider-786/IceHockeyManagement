package com.icehockey.controller;

import com.icehockey.model.Player;
import com.icehockey.repository.PlayerRepository;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/players")
public class PlayerRestController {

    private final PlayerRepository repo;

    public PlayerRestController(PlayerRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Flux<Player> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Player> getById(@PathVariable String id) {
        return repo.findById(id);
    }

    @GetMapping("/team/{teamId}")
    public Flux<Player> getByTeamId(@PathVariable String teamId) {
        return repo.findByTeamId(teamId);
    }

    @PostMapping
    public Mono<Player> create(@RequestBody Player player) {
        return repo.save(player);
    }

    @PutMapping("/{id}")
    public Mono<Player> update(@PathVariable String id, @RequestBody Player player) {
        player.setId(id);
        return repo.save(player);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return repo.deleteById(id);
    }

}
