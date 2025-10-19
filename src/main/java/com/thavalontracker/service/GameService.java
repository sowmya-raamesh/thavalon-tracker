package com.thavalontracker.service;

import com.thavalontracker.model.Mission;
import com.thavalontracker.model.Player;
import com.thavalontracker.model.GameUtils;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class GameService {

    private List<Player> players = new ArrayList<>();
    private List<Mission> missions = new ArrayList<>();

    /** Start a new game */
    public void startGame(List<String> names) {
        players.clear();
        missions.clear();
        for (String name : names) {
            players.add(new Player(name));
        }
    }

    /** Add a mission result */
    public void addMission(Mission mission) {
        missions.add(mission);
        updatePlayerStats(mission);
    }

    /** Return players */
    public List<Player> getPlayers() {
        return players;
    }

    /** Return missions */
    public List<Mission> getMissions() {
        return missions;
    }

    /** Reset game */
    public void resetGame() {
        players.clear();
        missions.clear();
    }

    /** Helper: update player evil stats */
    private void updatePlayerStats(Mission mission) {
        if (mission.getTeam() == null) return;

        for (Player player : players) {
            if (mission.getTeam().contains(player.getName())) {
                player.setMissionsOn(player.getMissionsOn() + 1);
                if (!mission.isMissionSuccess()) {
                    player.setMissionsFailed(player.getMissionsFailed() + 1);
                    player.setEvilScore(player.getEvilScore() + 2);
                } else {
                    player.setEvilScore(player.getEvilScore() - 1);
                }
            }
        }
    }

    /** Get required team size for a given mission (questNumber: 1-5) */
    public int getRequiredTeamSize(int questNumber) {
        return GameUtils.getTeamSize(players.size(), questNumber);
    }

    /** Get Good/Evil split for the current game */
    public int[] getGoodEvilSplit() {
        return GameUtils.getGoodEvilSplit(players.size());
    }
}