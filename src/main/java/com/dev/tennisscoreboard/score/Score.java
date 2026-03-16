package com.dev.tennisscoreboard.score;

import com.dev.tennisscoreboard.util.ProjectConstants;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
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

    private boolean playerOneServer;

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

    private void removePlayerOnePoint() {
        this.playerOnePoints = this.playerOnePoints.previous();
    }

    private void removePlayerTwoPoint() {
        this.playerTwoPoints = this.playerTwoPoints.previous();
    }

    private void resetPoints() {
        playerOnePoints = Point.ZERO;
        playerTwoPoints = Point.ZERO;
        playerOneTieBreakPoints = ProjectConstants.INITIAL_GAME_SCORE;
        playerTwoTieBreakPoints = ProjectConstants.INITIAL_GAME_SCORE;
    }

    private void resetGames() {
        playerOneGames = ProjectConstants.INITIAL_GAME_SCORE;
        playerTwoGames = ProjectConstants.INITIAL_GAME_SCORE;
    }

    private void addTieBreakPoints() {
        if (isPlayerOneServer()) {
            playerOneTieBreakPoints++;
        } else {
            playerTwoTieBreakPoints++;
        }
    }

    private void addPoint() {
        if (isPlayerOneServer()) {
            playerOnePoints = playerOnePoints.next();
        } else {
            playerTwoPoints = playerTwoPoints.next();
        }
    }

    private void addGame() {
        resetPoints();
        if (isPlayerOneServer()) {
            playerOneGames++;
        } else {
            playerTwoGames++;
        }
    }

    private void addSet() {
        resetPoints();
        resetGames();

        if (isPlayerOneServer()) {
            playerOneSets++;
        } else {
            playerTwoSets++;
        }
    }

    private void checkGames() {
        if (isTieBreak()) {
            /// Tie-break
            /// played to 7 points (mandatory 2-point advantage) else game played
            if ((getPlayerOneTieBreakPoints() < 7) && (getPlayerTwoTieBreakPoints() < 7)) {
                addTieBreakPoints();
            } else {
                if (playerOneServer) {
                    if (getPlayerOneTieBreakPoints() >= 7) {
                        addSet();
                    }
                } else {
                    if (getPlayerTwoTieBreakPoints() >= 7) {
                        addSet();
                    }
                }
            }
        } else {
            if ((getPlayerOnePoints().equals(Point.ADVANTAGE))
                && (Integer.parseInt(getPlayerTwoPoints().getValue()) < 40)) {
                /// If player1 -> ADVANTAGE and player2 -> points < 40 => player1 -> Game++
                if (playerOneServer) {
                    addGame();
                }
            } else if ((getPlayerTwoPoints().equals(Point.ADVANTAGE))
                       && (Integer.parseInt(getPlayerOnePoints().getValue()) < 40)) {
                /// If player2 -> ADVANTAGE and player1 -> points < 40 => player2 -> Game++
                if (!playerOneServer) {
                    addGame();
                }
            } else if ((getPlayerOnePoints().equals(Point.FORTY))
                       && (getPlayerTwoPoints().equals(Point.FORTY))) {
                /// player1 - player2 (40 - 40) (DEUCE)
                if (playerOneServer) {
                    /// player1 point++
                    addPoint();
                } else {
                    /// player2 point++
                    addPoint();
                }
            } else if ((getPlayerOnePoints().equals(Point.ADVANTAGE))
                       && (getPlayerTwoPoints().equals(Point.FORTY))) {
                /// player1 - player2 (AD - 40)
                if (playerOneServer) {
                    /// player1 point++
                    /// win player1 -> Game++
                    addGame();
                } else {
                    /// player2 serves
                    /// player1 point--
                    /// player1 - player2 (40 - 40)
                    removePlayerOnePoint();
                }
            } else if ((getPlayerOnePoints().equals(Point.FORTY))
                       && (getPlayerTwoPoints().equals(Point.ADVANTAGE))) {
                /// player1 - player2 (40 - AD)
                if (!playerOneServer) {
                    /// player2 point++
                    /// win player2 -> Game++
                    addGame();
                } else {
                    /// player1 serves
                    /// player2 point--
                    /// player1 - player2 (40 - 40)
                    removePlayerTwoPoint();
                }
            } else {
                if (!isFinished()) {
                    addPoint();
                }
            }
        }
    }

    private void checkSets() {
        if (playerOneServer) {
            if (((getPlayerOneGames() == 6) && (getPlayerTwoGames() <= 4))
                || ((getPlayerOneGames() == 7) && (getPlayerTwoGames() == 5))) {
                addSet();
            }
        } else {
            if (((getPlayerTwoGames() == 6) && (getPlayerOneGames() <= 4))
                || ((getPlayerTwoGames() == 7) && (getPlayerOneGames() == 5))) {
                addSet();
            }
        }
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

    public void count(boolean flag) {
        this.playerOneServer = flag;
        checkSets();
        checkGames();
    }
}
