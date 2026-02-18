package com.example.demo;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface IncidentRepository extends MongoRepository<IncidentTrack, String>,IncidentCustomRepository {
    
}
