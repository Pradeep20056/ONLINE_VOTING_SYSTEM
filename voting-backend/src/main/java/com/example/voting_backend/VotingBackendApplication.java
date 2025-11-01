package com.example.voting_backend;

// Import these new classes
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.voting_backend.model.Candidate;
import com.example.voting_backend.repository.CandidateRepository;

@SpringBootApplication
public class VotingBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(VotingBackendApplication.class, args);
    }

    // --- ADD THIS METHOD ---
    @Bean
    public CommandLineRunner loadData(CandidateRepository repository) {
        return args -> {
            // Delete all existing data to start fresh
            repository.deleteAll();

            // Create and save new candidates
            repository.save(new Candidate("Candidate A"));
            repository.save(new Candidate("Candidate B"));
            repository.save(new Candidate("Candidate C"));

            System.out.println("Loaded 3 candidates into the database.");
        };
    }
    // -----------------------

}