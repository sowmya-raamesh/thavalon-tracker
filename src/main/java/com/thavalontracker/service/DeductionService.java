package com.thavalontracker.service;

import com.thavalontracker.model.Player;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

/**
 * DeductionService analyzes player behavior (missions + votes)
 * and provides a best-guess classification.
 */
@Service
public class DeductionService {

    public static class DeductionReport {
        public List<String> evilPlayers;
        public List<String> goodPlayers;
        public String merlin;

        public DeductionReport(List<String> evilPlayers, List<String> goodPlayers, String merlin) {
            this.evilPlayers = evilPlayers;
            this.goodPlayers = goodPlayers;
            this.merlin = merlin;
        }
    }

    /** Generate simple deduction report based on current player stats */
    public DeductionReport generateReport(List<Player> players) {
        if (players == null || players.isEmpty()) {
            return new DeductionReport(Collections.emptyList(), Collections.emptyList(), null);
        }

        // Example heuristic scoring
        List<String> evil = players.stream()
                .filter(p -> p.getEvilScore() > 3)
                .map(Player::getName)
                .collect(Collectors.toList());

        List<String> good = players.stream()
                .filter(p -> p.getEvilScore() < 0)
                .map(Player::getName)
                .collect(Collectors.toList());

        // Simplified Merlin guess (lowest evil score among goods)
        String merlin = good.stream()
                .findFirst()
                .orElse(null);

        return new DeductionReport(evil, good, merlin);
    }
}