
package com.example.voting_backend.repository;

import com.example.voting_backend.model.Candidate;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface CandidateRepository extends MongoRepository<Candidate, String> {
    // Spring Data MongoDB will auto-create this method!
    Optional<Candidate> findByName(String name);
}