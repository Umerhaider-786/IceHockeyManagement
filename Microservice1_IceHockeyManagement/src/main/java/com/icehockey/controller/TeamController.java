package com.icehockey.controller;

import com.icehockey.model.Team;
import com.icehockey.repository.TeamRepository;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.result.view.Rendering;

@Controller
@RequestMapping("/teams")
public class TeamController {

    private final TeamRepository repo;

    public TeamController(TeamRepository repo) {
        this.repo = repo;
    }
    
    @GetMapping
    public Mono<Rendering> listTeams() {
        return repo.findAll().collectList()
                .map(teams ->
                        Rendering.view("teams")
                                 .modelAttribute("teams", teams)
                                 .modelAttribute("team", new Team())
                                 .build()
                );
    }
    
    @GetMapping("/edit/{id}")
    public Mono<Rendering> editTeam(@PathVariable String id) {

        Mono<Team> teamMono = repo.findById(id);
        Mono<?> teamsMono = repo.findAll().collectList();

        return Mono.zip(teamMono, teamsMono)
                .map(tuple ->
                        Rendering.view("teams")
                                 .modelAttribute("team", tuple.getT1())
                                 .modelAttribute("teams", tuple.getT2())
                                 .build()
                );
    }
  
    @PostMapping
    public Mono<String> saveTeam(@ModelAttribute Team t) {
    	if (t.getId() != null && t.getId().isEmpty()) {
            t.setId(null);
        }
        return repo.save(t).then(Mono.just("redirect:/teams"));
    }
    
    @GetMapping("/delete/{id}")
    public Mono<String> deleteTeam(@PathVariable String id) {
        return repo.deleteById(id).then(Mono.just("redirect:/teams"));
    }
    
}
