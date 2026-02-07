package com.dev.tennisscoreboard.model;

import lombok.*;

import java.util.UUID;

@Setter
@Getter
@ToString
//@NoArgsConstructor(force = true) - не работало с final полями
public class Match {
    private final UUID uuid;
    private final Player playerOne;
    private final Player playerTwo;

    private int player1Points = 0;
    private int player1Games = 0;
    private int player1Sets = 0;

    private int player2Points = 0;
    private int player2Games = 0;
    private int player2Sets = 0;

    public Match(UUID uuid, Player playerOne, Player playerTwo) {
        this.uuid = uuid;
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
    }

    public void addPointsPlayer1() {
        player1Points++;
    }

    public void addGamesPlayer1() {
        player1Games++;
    }

    public void addSetsPlayer1() {
        player1Sets++;
    }

    public void addPointsPlayer2() {
        player2Points++;
    }

    public void addGamesPlayer2() {
        player2Games++;
    }

    public void addSetsPlayer2() {
        player2Sets++;
    }

    public void resetPoints() {
        player1Points = 0;
        player2Points = 0;
    }

    public void resetGames() {
        player1Games = 0;
        player2Games = 0;
    }

}
