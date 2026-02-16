package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.FinishedMatchesPersistenceDao;
import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.dto.PageResponseDto;
import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.mapper.FinishedMatchMapper;
import com.dev.tennisscoreboard.model.Match;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.dev.tennisscoreboard.util.ProjectConstants.LIMIT;
import static com.dev.tennisscoreboard.util.ProjectConstants.START_PAGE;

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
        finishedMatchesPersistenceDao.saveFinishedMatch(match.getUuid(), playerOneId, playerTwoId, winnerPlayerId);
    }

//    public FinishedMatchDto getMatch(UUID matchId) {
//        if (finishedMatchesPersistenceDao.findFinishedMatchByUuid(matchId).isEmpty()) {
//            throw new MatchNotFoundException("Match not found in database");
//        }
//        return FinishedMatchMapper.INSTANCE.toDto(finishedMatchesPersistenceDao.findFinishedMatchByUuid(matchId).get());
//    }

    public PageResponseDto<FinishedMatchDto> getMatchesPage(int page) {
        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(finishedMatchesPersistenceDao.findAll(page, LIMIT));
        long totalCount = getCountMatches();
        int totalPages = (int) Math.ceil((double) totalCount / (double) LIMIT);

        return PageResponseDto.<FinishedMatchDto>builder()
                .data(matches)
                .currentPage(page)
                .pageSize(LIMIT)
                .totalElements(totalCount)
                .totalPages(totalPages)
                .build();
    }

    public PageResponseDto<FinishedMatchDto> getMatchesByPlayerName(String playerName, int page) {
        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(
                finishedMatchesPersistenceDao.findFinishedMatchesByPlayer(playerName, page, LIMIT));
        long totalCount = getCountMatchesByPlayerName(playerName);
        int totalPages = (int) Math.ceil((double) totalCount / (double) LIMIT);

        return PageResponseDto.<FinishedMatchDto>builder()
                .data(matches)
                .currentPage(page)
                .pageSize(LIMIT)
                .totalElements(totalCount)
                .totalPages(totalPages)
                .build();
    }

    public PageResponseDto<FinishedMatchDto> getEmptyMatch() {
        return PageResponseDto.<FinishedMatchDto>builder()
                .data(new ArrayList<>())
                .currentPage(START_PAGE)
                .pageSize(LIMIT)
                .totalElements(0)
                .totalPages(0)
                .build();
    }

    private long getCountMatches () {
        return finishedMatchesPersistenceDao.getCount();
    }

    private long getCountMatchesByPlayerName (String playerName) {
        return finishedMatchesPersistenceDao.getCountByPlayerName(playerName);
    }
}
