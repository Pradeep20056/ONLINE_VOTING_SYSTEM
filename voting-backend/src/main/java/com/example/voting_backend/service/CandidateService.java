package com.example.voting_backend.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.voting_backend.model.Candidate;
import com.example.voting_backend.repository.CandidateRepository;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Candidate createCandidate(Candidate candidate) {
        // You can add validation logic here
        return candidateRepository.save(candidate);
    }

    /**
     * Increments the vote count for a given candidate.
     * @param id The ID of the candidate to vote for.
     * @return The updated Candidate object.
     * @throws RuntimeException if the candidate is not found.
     */
    public Candidate incrementVote(String id) {
        Optional<Candidate> optionalCandidate = candidateRepository.findById(id);

        if (optionalCandidate.isEmpty()) {
            throw new RuntimeException("Candidate not found with id: " + id);
        }

        Candidate candidate = optionalCandidate.get();
        candidate.setVoteCount(candidate.getVoteCount() + 1);

        return candidateRepository.save(candidate);
    }
}
