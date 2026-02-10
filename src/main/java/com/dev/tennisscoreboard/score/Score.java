package com.dev.tennisscoreboard.score;

import lombok.Getter;

@Getter
public class Score {
    private Point playerOnePoints;
    private int playerOneGames;
    private int playerOneSets;

    private Point playerTwoPoints;
    private int playerTwoGames;
    private int playerTwoSets;

    private int playerOneTieBreakPoints;
    private int playerTwoTieBreakPoints;

    public Score() {
        playerOnePoints = Point.ZERO;
        playerOneGames = 0;
        playerOneSets = 0;
        playerTwoPoints = Point.ZERO;
        playerTwoGames = 0;
        playerTwoSets = 0;

        playerOneTieBreakPoints = 0;
        playerTwoTieBreakPoints = 0;
    }

    public void addPlayerOnePoint() {
        this.playerOnePoints = playerOnePoints.next();
    }

    public void removePlayerOnePoint() {
        this.playerOnePoints = playerOnePoints.previous();
    }

    public void addPlayerTwoPoint() {
        this.playerTwoPoints = playerTwoPoints.next();
    }

    public void removePlayerTwoPoint() {
        this.playerTwoPoints = playerTwoPoints.previous();
    }

    public void addPlayerOneGames() {
        playerOneGames++;
    }

    public void addPlayerTwoGames() {
        playerTwoGames++;
    }

    public void addPlayerOneSets() {
        playerOneSets++;
    }

    public void addPlayerTwoSets() {
        playerTwoSets++;
    }

    public void addPlayerOneTieBreakPoints() {
        playerOneTieBreakPoints++;
    }

    public void addPlayerTwoTieBreakPoints() {
        playerTwoTieBreakPoints++;
    }

    public void resetPoints() {
        playerOnePoints = Point.ZERO;
        playerTwoPoints = Point.ZERO;
        playerOneTieBreakPoints = 0;
        playerTwoTieBreakPoints = 0;
    }

    public void resetGames() {
        playerOneGames = 0;
        playerTwoGames = 0;
    }

    public boolean isFinished() {
        return playerOneSets == 2 && playerTwoSets == 2;
    }

    public boolean isTieBreak() {
        /// tie-break
        /// when:
        /// player1 -> 6 and player2 -> 6
        return (playerOneGames == 6 && playerTwoGames == 6);
    }

    public boolean isWinnerPlayerOne() {
        /// game to 2 sets (best of 3)
        return playerOneSets == 2;
    }
}
