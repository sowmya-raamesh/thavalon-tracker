package com.thavalontracker.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.*;

@Entity
@Data
public class Mission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int number;
    private String leader;
    private boolean missionSuccess;

    private int successCards;
    private int failCards;
    private int reverseCards;

    @ElementCollection
    private List<String> team = new ArrayList<>();

    @ElementCollection
    private Map<String, Boolean> votes = new HashMap<>();

    private boolean reversalPlayed;

    private List<VotingRound> votingRounds = new ArrayList<>();
    private Integer approvedRoundIndex; // which round was approved (if any)

    public boolean isReversalPlayed() {
        return reversalPlayed;
    }
    public void setReversalPlayed(boolean reversalPlayed) {
        this.reversalPlayed = reversalPlayed;
    }

    public List<VotingRound> getVotingRounds() { return votingRounds; }
    public void setVotingRounds(List<VotingRound> votingRounds) { this.votingRounds = votingRounds; }
    public Integer getApprovedRoundIndex() { return approvedRoundIndex; }
    public void setApprovedRoundIndex(Integer approvedRoundIndex) { this.approvedRoundIndex = approvedRoundIndex; }
}