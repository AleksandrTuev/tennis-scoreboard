package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.FinishedMatchesPersistenceDao;
import com.dev.tennisscoreboard.model.Match;

public class FinishedMatchesPersistenceService {
    private static final FinishedMatchesPersistenceService INSTANCE = new FinishedMatchesPersistenceService();

    private FinishedMatchesPersistenceService() {}

    public static FinishedMatchesPersistenceService getInstance() {
        return INSTANCE;
    }

    public void saveMatch(Match match, int winnerPlayerId) {
        int playerOneId = match.getPlayer1().id();
        int playerTwoId = match.getPlayer2().id();

        FinishedMatchesPersistenceDao.getInstance().saveFinishedMatch(playerOneId, playerTwoId, winnerPlayerId);
    }
}
