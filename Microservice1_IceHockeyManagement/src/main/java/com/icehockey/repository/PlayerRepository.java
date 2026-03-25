package com.icehockey.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import com.icehockey.model.Player;
import reactor.core.publisher.Flux;

public interface PlayerRepository extends ReactiveMongoRepository<Player, String> {
    Flux<Player> findByTeamId(String teamId);
}
