package com.voting.Voting_App.repositories;

import com.voting.Voting_App.model.Poll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PollRepositories extends JpaRepository<Poll,Long> {
}
