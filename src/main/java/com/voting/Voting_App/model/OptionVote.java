package com.voting.Voting_App.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class OptionVote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String voteOption;
    private Long voteCount = 0L;

    @ManyToOne
    @JoinColumn(name = "poll_id")
    private Poll poll;
}