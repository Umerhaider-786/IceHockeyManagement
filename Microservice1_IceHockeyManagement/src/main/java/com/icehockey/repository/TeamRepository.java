package com.icehockey.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import com.icehockey.model.Team;

public interface TeamRepository extends ReactiveMongoRepository<Team, String> {
}
