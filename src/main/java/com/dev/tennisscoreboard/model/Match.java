package com.dev.tennisscoreboard.model;

import java.util.UUID;

public class Match {
    private final UUID id;

    private final int idPlayer1;
    private int player1Points = 0;
    private int player1Games = 0;
    private int player1Sets = 0;

    private final int idPlayer2;
    private int player2Points = 0;
    private int player2Games = 0;
    private int player2Sets = 0;

    public Match(UUID id, int idPlayer1, int idPlayer2) {
        this.id = id;
        this.idPlayer1 = idPlayer1;
        this.idPlayer2 = idPlayer2;
    }

    public void setPlayer1Points(int player1Points) {
        this.player1Points = player1Points;
    }

    public void setPlayer1Games(int player1Games) {
        this.player1Games = player1Games;
    }

    public void setPlayer1Sets(int player1Sets) {
        this.player1Sets = player1Sets;
    }

    public void setPlayer2Points(int player2Points) {
        this.player2Points = player2Points;
    }

    public void setPlayer2Games(int player2Games) {
        this.player2Games = player2Games;
    }

    public void setPlayer2Sets(int player2Sets) {
        this.player2Sets = player2Sets;
    }

    public UUID getId() {
        return id;
    }

    public int getIdPlayer1() {
        return idPlayer1;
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

    public int getIdPlayer2() {
        return idPlayer2;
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
}
