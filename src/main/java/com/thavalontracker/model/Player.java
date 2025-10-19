package com.thavalontracker.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int evilScore = 0;
    private int missionsOn = 0;
    private int missionsFailed = 0;
    private int votesYesFailed = 0;
    private int votesYesSuccess = 0;

    public Player(String name) {
        this.name = name;
    }

    public Player() {
        // Default constructor for JPA
    }
}