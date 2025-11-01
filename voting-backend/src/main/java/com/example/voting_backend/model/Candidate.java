
package com.example.voting_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data; // Needs Lombok dependency

@Data
@Document(collection = "candidates")
public class Candidate {

    @Id
    private String id;
    private String name;
    private int voteCount;

    public Candidate(String name) {
        this.name = name;
        this.voteCount = 0;
    }
}