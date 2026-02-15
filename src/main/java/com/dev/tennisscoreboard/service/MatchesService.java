package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.FinishedMatchesPersistenceDao;
import com.dev.tennisscoreboard.dao.MatchesDao;
import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.dto.PageResponseDto;
import com.dev.tennisscoreboard.mapper.FinishedMatchMapper;
import com.dev.tennisscoreboard.util.ProjectConstants;

import static com.dev.tennisscoreboard.util.ProjectConstants.LIMIT;
import static com.dev.tennisscoreboard.util.ProjectConstants.START_PAGE;

import java.util.ArrayList;
import java.util.List;

public class MatchesService {
    private static final MatchesService INSTANCE = new MatchesService();
    private static final MatchesDao matchesDao = MatchesDao.getInstance();
    private static final FinishedMatchesPersistenceDao finishedMatchesPersistenceDao
            = FinishedMatchesPersistenceDao.getInstance();

    private MatchesService() {}

    public static MatchesService getInstance() {
        return INSTANCE;
    }

    public PageResponseDto<FinishedMatchDto> getMatchesPage(int page) {
        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(matchesDao.findAll(page, LIMIT));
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
        //todo возвращает все матчи не учитывая лимит страницы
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
        //todo не лаконично
        return PageResponseDto.<FinishedMatchDto>builder()
                .data(new ArrayList<>())
                .currentPage(START_PAGE)
                .pageSize(LIMIT)
                .totalElements(0)
                .totalPages(0)
                .build();
    }

    private long getCountMatches () {
        return matchesDao.getCount();
    }

    private long getCountMatchesByPlayerName (String playerName) {
        return matchesDao.getCountByPlayerName(playerName);
    }
}
