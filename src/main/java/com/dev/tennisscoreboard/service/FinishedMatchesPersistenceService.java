package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.FinishedMatchesPersistenceDao;
import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.mapper.FinishedMatchMapper;
import com.dev.tennisscoreboard.model.Match;

import java.util.UUID;

public class FinishedMatchesPersistenceService {
    private static final FinishedMatchesPersistenceService INSTANCE = new FinishedMatchesPersistenceService();
    private final FinishedMatchesPersistenceDao finishedMatchesPersistenceDao
            = FinishedMatchesPersistenceDao.getInstance();

    private FinishedMatchesPersistenceService() {}

    public static FinishedMatchesPersistenceService getInstance() {
        return INSTANCE;
    }

    public void saveMatch(Match match, int winnerPlayerId) {
        int playerOneId = match.getPlayerOne().id();
        int playerTwoId = match.getPlayerTwo().id();

        FinishedMatchesPersistenceDao.getInstance().saveFinishedMatch(
                match.getUuid(), playerOneId, playerTwoId, winnerPlayerId);
    }

    public FinishedMatchDto getMatch(UUID matchId) {
        if (finishedMatchesPersistenceDao.findFinishedMatchByUuid(matchId).isEmpty()) {
            throw new MatchNotFoundException("Match not found in database");
        }
        return FinishedMatchMapper.INSTANCE.toDto(finishedMatchesPersistenceDao.findFinishedMatchByUuid(matchId).get());
    }
}
