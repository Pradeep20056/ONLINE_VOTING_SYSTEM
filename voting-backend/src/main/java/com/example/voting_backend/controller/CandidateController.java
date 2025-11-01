package com.example.voting_backend.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.voting_backend.model.Candidate;
import com.example.voting_backend.service.CandidateService;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    // Inject the service instead of the repository
    @Autowired
    private CandidateService candidateService;

    // GET endpoint to fetch all candidates
    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }

    // POST endpoint to create a new candidate
    @PostMapping
    public Candidate createCandidate(@RequestBody Candidate candidate) {
        return candidateService.createCandidate(candidate);
    }

    /**
     * PUT endpoint to increment a vote for a candidate.
     * We use PUT because we are updating an existing resource.
     */
    @PutMapping("/{id}/vote")
    public ResponseEntity<Candidate> voteForCandidate(@PathVariable String id) {
        try {
            Candidate updatedCandidate = candidateService.incrementVote(id);
            return ResponseEntity.ok(updatedCandidate);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
