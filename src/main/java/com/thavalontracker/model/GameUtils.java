package com.thavalontracker.model;

public class GameUtils {
    // Utility method to get required team size for a quest
    public static int getTeamSize(int playerCount, int questNumber) {
        int[][] teamSizes = {
            {2, 3, 2, 3, 3}, // 5 players
            {2, 3, 4, 3, 4}, // 6 players
            {2, 3, 3, 4, 4}, // 7 players
            {3, 4, 4, 5, 5}, // 8 players
            {3, 4, 4, 5, 5}, // 9 players
            {3, 4, 4, 5, 5}  // 10 players
        };
        if (playerCount < 5 || playerCount > 10 || questNumber < 1 || questNumber > 5) {
            throw new IllegalArgumentException("Invalid player count or quest number");
        }
        return teamSizes[playerCount - 5][questNumber - 1];
    }

    // Utility method to get Good/Evil split
    public static int[] getGoodEvilSplit(int playerCount) {
        int[][] splits = {
            {3, 2}, // 5 players
            {4, 2}, // 6 players
            {4, 3}, // 7 players
            {5, 3}, // 8 players
            {6, 3}, // 9 players
            {6, 4}  // 10 players
        };
        if (playerCount < 5 || playerCount > 10) {
            throw new IllegalArgumentException("Invalid player count");
        }
        return splits[playerCount - 5];
    }
}

