package com.dev.tennisscoreboard.score;

import com.dev.tennisscoreboard.util.ProjectConstants;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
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
        playerOneGames = ProjectConstants.INITIAL_GAME_SCORE;
        playerOneSets = ProjectConstants.INITIAL_GAME_SCORE;
        playerTwoPoints = Point.ZERO;
        playerTwoGames = ProjectConstants.INITIAL_GAME_SCORE;
        playerTwoSets = ProjectConstants.INITIAL_GAME_SCORE;

        playerOneTieBreakPoints = ProjectConstants.INITIAL_GAME_SCORE;
        playerTwoTieBreakPoints = ProjectConstants.INITIAL_GAME_SCORE;
    }

    public void addPlayerOnePoint() {
        this.playerOnePoints = this.playerOnePoints.next();
    }

    public void removePlayerOnePoint() {
        this.playerOnePoints = this.playerOnePoints.previous();
    }

    public void addPlayerTwoPoint() {
        this.playerTwoPoints = this.playerTwoPoints.next();
    }

    public void removePlayerTwoPoint() {
        this.playerTwoPoints = this.playerTwoPoints.previous();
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
        playerOneTieBreakPoints = ProjectConstants.INITIAL_GAME_SCORE;
        playerTwoTieBreakPoints = ProjectConstants.INITIAL_GAME_SCORE;
    }

    public void resetGames() {
        playerOneGames = ProjectConstants.INITIAL_GAME_SCORE;
        playerTwoGames = ProjectConstants.INITIAL_GAME_SCORE;
    }

    public boolean isFinished() {
        return playerOneSets == 2 || playerTwoSets == 2;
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
