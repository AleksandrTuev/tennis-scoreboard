package com.dev.tennisscoreboard.model;

import java.util.UUID;

public class Match {
    private final UUID id;

    private final Player player1;
    private int player1Points = 0;
    private int player1Games = 0;
    private int player1Sets = 0;

    private final Player player2;
    private int player2Points = 0;
    private int player2Games = 0;
    private int player2Sets = 0;

    public Match(UUID id, Player player1, Player player2) {
        this.id = id;
        this.player1 = player1;
        this.player2 = player2;
    }

    public void setPlayer1Points() {
        player1Points++;
    }

    public void setPlayer1Games() {
        player1Games++;
    }

    public void setPlayer1Sets() {
        player1Sets++;
    }

    public void setPlayer2Points() {
        player2Points++;
    }

    public void setPlayer2Games() {
        player2Games++;
    }

    public void setPlayer2Sets() {
        player2Sets++;
    }

    public UUID getId() {
        return id;
    }

    public Player getPlayer1() {
        return player1;
    }

    public int getPlayer1Points() {
        return player1Points;
    }

    public int getPlayer1Games() {
        return player1Games;
    }

    public int getPlayer1Sets() {
        return player1Sets;
    }

    public Player getPlayer2() {
        return player2;
    }

    public int getPlayer2Points() {
        return player2Points;
    }

    public int getPlayer2Games() {
        return player2Games;
    }

    public int getPlayer2Sets() {
        return player2Sets;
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
