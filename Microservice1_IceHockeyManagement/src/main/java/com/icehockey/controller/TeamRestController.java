package com.icehockey.controller;

import com.icehockey.model.Team;
import com.icehockey.repository.TeamRepository;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/teams")
public class TeamRestController {

    private final TeamRepository repo;

    public TeamRestController(TeamRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Flux<Team> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Team> getById(@PathVariable String id) {
        return repo.findById(id);
    }

    @PostMapping
    public Mono<Team> create(@RequestBody Team team) {
        return repo.save(team);
    }

    @PutMapping("/{id}")
    public Mono<Team> update(@PathVariable String id, @RequestBody Team team) {
        team.setId(id);
        return repo.save(team);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return repo.deleteById(id);
    }
}
