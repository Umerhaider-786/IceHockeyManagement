package com.hockey.gateway.controller;

import com.hockey.gateway.model.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/gateway/players")
public class PlayerController {

    @Autowired
    private WebClient webClient;

    @GetMapping
    public Flux<Player> getPlayers() {
        return webClient.get()
                .uri("/api/players")
                .retrieve()
                .bodyToFlux(Player.class);
    }

    @PostMapping
    public Mono<Player> addPlayer(@RequestBody Player player) {
        return webClient.post()
                .uri("/api/players")
                .bodyValue(player)
                .retrieve()
                .bodyToMono(Player.class);
    }

    @PutMapping("/{id}")
    public Mono<Player> updatePlayer(@PathVariable String id, @RequestBody Player player) {
        return webClient.put()
                .uri("/api/players/" + id)
                .bodyValue(player)
                .retrieve()
                .bodyToMono(Player.class);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deletePlayer(@PathVariable String id) {
        return webClient.delete()
                .uri("/api/players/" + id)
                .retrieve()
                .bodyToMono(Void.class);
    }
}
