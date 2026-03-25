package com.icehockey.controller;

import com.icehockey.model.Player;
import com.icehockey.repository.PlayerRepository;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.result.view.Rendering;

@Controller
@RequestMapping("/players")
public class PlayerController {

    private final PlayerRepository repo;

    public PlayerController(PlayerRepository repo) {
        this.repo = repo;
    }
    
    @GetMapping
    public Mono<Rendering> listPlayers() {
        return repo.findAll().collectList()
                .map(players ->
                        Rendering.view("players")
                                 .modelAttribute("players", players)
                                 .modelAttribute("player", new Player())
                                 .build()
                );
    }

    @GetMapping("/edit/{id}")
    public Mono<Rendering> editPlayer(@PathVariable String id) {

        Mono<Player> playerMono = repo.findById(id);
        Mono<?> playersMono = repo.findAll().collectList();

        return Mono.zip(playerMono, playersMono)
                .map(tuple ->
                        Rendering.view("players")
                                 .modelAttribute("player", tuple.getT1())
                                 .modelAttribute("players", tuple.getT2())
                                 .build()
                );
    }
      
    @PostMapping 
    public Mono<String> savePlayer(@ModelAttribute Player p) { 
    	if (p.getId() != null && p.getId().isEmpty()) {
            p.setId(null);
        }
    	return repo.save(p).then(Mono.just("redirect:/players"));
    }

    @GetMapping("/delete/{id}")
    public Mono<String> deletePlayer(@PathVariable String id) {
        return repo.deleteById(id).then(Mono.just("redirect:/players"));
    }
}

