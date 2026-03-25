package com.hockey.gateway.controller;

import com.hockey.gateway.model.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/gateway/teams")
public class TeamController {

    @Autowired
    private WebClient webClient;

    @GetMapping
    public Flux<Team> getTeams() {
        return webClient.get()
                .uri("/api/teams")
                .retrieve()
                .bodyToFlux(Team.class);
    }

    @PostMapping
    public Mono<Team> addTeam(@RequestBody Team team) {
        return webClient.post()
                .uri("/api/teams")
                .bodyValue(team)
                .retrieve()
                .bodyToMono(Team.class);
    }

    @PutMapping("/{id}")
    public Mono<Team> updateTeam(@PathVariable String id, @RequestBody Team team) {
        return webClient.put()
                .uri("/api/teams/" + id)
                .bodyValue(team)
                .retrieve()
                .bodyToMono(Team.class);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteTeam(@PathVariable String id) {
        return webClient.delete()
                .uri("/api/teams/" + id)
                .retrieve()
                .bodyToMono(Void.class);
    }
}
