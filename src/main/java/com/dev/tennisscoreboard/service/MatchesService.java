package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.MatchesDao;
import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.dto.PageResponseDto;
import com.dev.tennisscoreboard.mapper.FinishedMatchMapper;

import static com.dev.tennisscoreboard.util.ProjectConstants.LIMIT;

import java.util.List;

public class MatchesService {
    private static final MatchesService INSTANCE = new MatchesService();
    private static final MatchesDao matchesDao = MatchesDao.getInstance();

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

    public long getCountMatches () {
        return matchesDao.getCount();
    }
}
