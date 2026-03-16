package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.score.Score;
import lombok.Getter;

@Getter
public class MatchScoreCalculationService {
    private static final MatchScoreCalculationService INSTANCE = new MatchScoreCalculationService();

    private static final FinishedMatchesPersistenceService finishedMatchesPersistenceService
            = FinishedMatchesPersistenceService.getInstance();

    private Match match;
    private int playerOneId;
    private int playerTwoId;
    private boolean playerOneServer;
    private Score score;

    private MatchScoreCalculationService() {}

    private boolean isPlayerOneServes(Match match, int playerId) {
        return match.getPlayerOne().getId() == playerId;
    }

    private int getWinnerId() {
        if (score.getPlayerOneSets() > score.getPlayerTwoSets()) {
            return playerOneId;
        } else {
            return playerTwoId;
        }
    }

    private void saveFinishedMatch(int winnerPlayerId) {
        finishedMatchesPersistenceService.saveMatch(match, winnerPlayerId);
    }

    public static MatchScoreCalculationService getInstance() {
        return INSTANCE;
    }

    public void calculateMatchScore(Match match, int playerId) {
        initializeVariables(match, playerId);
        increase();
    }

    public void increase() {
        score.count(playerOneServer);
        if (isMatchOver()) {
            saveFinishedMatch(getWinnerId());
        }
    }

    public void initializeVariables(Match match, int playerId) {
        try {
            this.match = match;
            this.playerOneServer = isPlayerOneServes(match, playerId);
            this.playerOneId = match.getPlayerOne().getId();
            this.playerTwoId = match.getPlayerTwo().getId();
            this.score = match.getScore();
        } catch (NullPointerException e) {
            throw new MatchNotFoundException("Match not found", e);
        }
    }

    public boolean isMatchOver() {
        return score.isFinished();
    }
}
