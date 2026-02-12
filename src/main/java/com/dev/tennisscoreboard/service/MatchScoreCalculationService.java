package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.score.Point;
import com.dev.tennisscoreboard.score.Score;

import java.util.UUID;

public class MatchScoreCalculationService {
    private static final MatchScoreCalculationService INSTANCE = new MatchScoreCalculationService();

    private static final OngoingMatchesService ongoingMatchesService = OngoingMatchesService.getInstance();
    private static final FinishedMatchesPersistenceService finishedMatchesPersistenceService
            = FinishedMatchesPersistenceService.getInstance();

    private Match match;
    private int playerOneId;
    private int playerTwoId;
    private boolean playerOneServer;
    private Score score;

    private MatchScoreCalculationService() {}

    public static MatchScoreCalculationService getInstance() {
        return INSTANCE;
    }

    public void calculateMatchScore(UUID uuid, int playerId) {
        initializeVariables(uuid, playerId);

        if (score.isTieBreak()) {
            addTieBreakPoints();
        } else {
            addPoint();
        }
    }

    private void initializeVariables(UUID uuid, int playerId) {
        try {
            this.match = ongoingMatchesService.getMatch(uuid);
            isPlayerOneServes(match, playerId);
            this.playerOneId = match.getPlayerOne().id();
            this.playerTwoId = match.getPlayerTwo().id();
            this.score = match.getScore();
        } catch (NullPointerException e) {
            throw new MatchNotFoundException("Match not found");
        }
    }

    private void isPlayerOneServes(Match match, int playerId) {
        this.playerOneServer = match.getPlayerOne().id() == playerId;
    }

    private void addPoint() {
        if (playerOneServer) {
            score.addPlayerOnePoint();
        } else {
            score.addPlayerTwoPoint();
        }
        checkPoints();
    }

    private void addTieBreakPoints() {
        if (playerOneServer) {
            score.addPlayerOneTieBreakPoints();
        } else {
            score.addPlayerTwoTieBreakPoints();
        }
        checkGames();
    }

    private void checkPoints() {
        /// If player1 -> ADVANTAGE and player2 -> points < 40 => player1 -> Game++
        /// If player2 -> ADVANTAGE and player1 -> points < 40 => player2 -> Game++
        if ((score.getPlayerOnePoints().equals(Point.ADVANTAGE))
            && (Integer.parseInt(score.getPlayerTwoPoints().getValue()) < 40)) {
            addGame();
        } else if ((score.getPlayerTwoPoints().equals(Point.ADVANTAGE))
                   && (Integer.parseInt(score.getPlayerOnePoints().getValue()) < 40)) {
            addGame();
        }

        /// DEUCE
        if ((score.getPlayerOnePoints().equals(Point.FORTY))
            && (score.getPlayerTwoPoints().equals(Point.FORTY))) {
            /// player1 - player2 (40 - 40) (DEUCE)
            if (playerOneServer) {
                /// player1 point++
                addPoint();
            } else {
                /// player2 point++
                addPoint();
            }
        } else if ((score.getPlayerOnePoints().equals(Point.ADVANTAGE))
                   && (score.getPlayerTwoPoints().equals(Point.FORTY))) {
            /// player1 - player2 (AD - 40)
            if (playerOneServer) {
                /// player1 point++
                /// win player1 -> Game++
                addGame();
            } else {
                /// player2 serves
                /// player1 point--
                /// player1 - player2 (40 - 40)
                score.removePlayerOnePoint();
            }
        } else if ((score.getPlayerOnePoints().equals(Point.FORTY))
                   && (score.getPlayerTwoPoints().equals(Point.ADVANTAGE))) {
            /// player1 - player2 (40 - AD)
            if (!playerOneServer) {
                /// player2 point++
                /// win player2 -> Game++
                addGame();
            } else {
                /// player1 serves
                /// player2 point--
                /// player1 - player2 (40 - 40)
                score.removePlayerTwoPoint();
            }
        }
    }

    private void addGame() {
        score.resetPoints();

        if (playerOneServer) {
            score.addPlayerOneGames();
        } else {
            score.addPlayerTwoGames();
        }
        checkGames();
    }

    private void checkGames() {
        if (score.isTieBreak()) {
            /// Tie-break
            /// played to 7 points (mandatory 2-point advantage) else game played
            if (playerOneServer) {
                if ((score.getPlayerOneTieBreakPoints() >= 7)
                    && (score.getPlayerOneTieBreakPoints() - score.getPlayerTwoTieBreakPoints() > 2)) {
                    addSet();
                }
            } else {
                if ((score.getPlayerTwoTieBreakPoints() >= 7)
                    && (score.getPlayerTwoTieBreakPoints() - score.getPlayerOneTieBreakPoints() > 2)) {
                    addSet();
                }
            }
        } else {
            /// To win a set, you need to win at least 6 games and have a 2-game advantage
            /// Exception:
            /// - If the score becomes 5-5, the set continues until 7 games are won (for example, 7-5)
            /// - If the score reaches 6-6, a special game is called - a tie-break, and the set ends with a score of 7-6.
            if (playerOneServer) {
                if (((score.getPlayerOneGames() == 6) && (score.getPlayerTwoGames() <= 4))
                    || ((score.getPlayerOneGames() == 7) && (score.getPlayerTwoGames() == 5))) {
                    addSet();
                }
            } else {
                if (((score.getPlayerTwoGames() == 6) && (score.getPlayerOneGames() <= 4))
                    || ((score.getPlayerTwoGames() == 7) && (score.getPlayerOneGames() == 5))) {
                    addSet();
                }
            }
        }
    }

    private void addSet() {
        score.resetPoints();
        score.resetGames();

        if (playerOneServer) {
            score.addPlayerOneSets();
        } else {
            score.addPlayerTwoSets();
        }
        checkSets();
    }

    private void checkSets() {
        if (score.isFinished()) {
            if (score.isWinnerPlayerOne()) {
                saveFinishedMatch(playerOneId);
            } else {
                saveFinishedMatch(playerTwoId);
            }
        }
    }

    private void deleteMatchFromOngoingMatches() {
        OngoingMatchesService.getInstance().deleteMatch(match.getUuid());
    }

    private void saveFinishedMatch(int winnerPlayerId) {
        finishedMatchesPersistenceService.saveMatch(match, winnerPlayerId);
        deleteMatchFromOngoingMatches();
    }
}
