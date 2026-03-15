package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.repository.MatchRepository;
import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.dto.PageResponseDto;
import com.dev.tennisscoreboard.mapper.FinishedMatchMapper;
import com.dev.tennisscoreboard.model.FinishedMatch;
import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.model.Player;

import java.util.List;
import java.util.UUID;

import static com.dev.tennisscoreboard.util.ProjectConstants.LIMIT;

public class FinishedMatchesPersistenceService {
    private static final FinishedMatchesPersistenceService INSTANCE = new FinishedMatchesPersistenceService();
//    private final FinishedMatchesRepository finishedMatchesRepository
//            = FinishedMatchesPersistenceDao.getInstance();
    private final MatchRepository matchRepository = MatchRepository.getInstance();

    private FinishedMatchesPersistenceService() {}

    public static FinishedMatchesPersistenceService getInstance() {
        return INSTANCE;
    }

    public void saveMatch(Match match, int winnerPlayerId) {
        UUID uuid = match.getUuid();
        Player playerOne = match.getPlayerOne();
        Player playerTwo = match.getPlayerTwo();

        int playerOneId = playerOne.getId();
//        int playerTwoId = match.getPlayerTwo().getId();

//        finishedMatchesPersistenceDao.saveFinishedMatch(match.getUuid(), playerOneId, playerTwoId, winnerPlayerId);
        Player winner;
        if (winnerPlayerId == playerOneId) {
            winner = match.getPlayerOne();
        } else {
            winner = match.getPlayerTwo();
        }

        FinishedMatch finishedMatch = new FinishedMatch(uuid, playerOne, playerTwo, winner);

        matchRepository.save(finishedMatch);
    }

    public PageResponseDto<FinishedMatchDto> getMatchesPage(int page) {
//        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(finishedMatchesPersistenceDao.findAll(page, LIMIT));
        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(matchRepository.findAll(page, LIMIT));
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
//        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(
//                finishedMatchesPersistenceDao.findFinishedMatchesByPlayer(playerName, page, LIMIT));
        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(
                matchRepository.findAllByFilter(playerName, page, LIMIT));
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

    private long getCountMatches () {
//        return finishedMatchesPersistenceDao.getCount();
        return matchRepository.countAll();
    }

    private long getCountMatchesByPlayerName (String playerName) {
//        return finishedMatchesPersistenceDao.getCountByPlayerName(playerName);
        return matchRepository.countAllByFilter(playerName);
    }
}
