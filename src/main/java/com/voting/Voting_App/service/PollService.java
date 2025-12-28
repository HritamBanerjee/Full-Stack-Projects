package com.voting.Voting_App.service;

import com.voting.Voting_App.model.Poll;
import com.voting.Voting_App.model.PollOption;
import com.voting.Voting_App.repositories.PollRepositories;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollService {

    private final PollRepositories pollRepository;

    public PollService(PollRepositories pollRepository) {
        this.pollRepository = pollRepository;
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public java.util.Optional<Poll> getPollById(Long id) {
        return pollRepository.findById(id);
    }

    // Fixed: single vote method, using correct types and saving changes
    public void vote(Long pollId, int optionIndex) {
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll not found"));

        List<PollOption> options = poll.getOptions();

        if (optionIndex < 0 || optionIndex >= options.size()) {
            throw new IllegalArgumentException("Invalid option index");
        }

        PollOption selectedOption = options.get(optionIndex);
        selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);

        pollRepository.save(poll);
    }
}