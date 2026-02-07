package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.MatchesDao;
import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.dto.PageResponseDto;
import com.dev.tennisscoreboard.mapper.FinishedMatchMapper;
import com.dev.tennisscoreboard.util.ProjectConstants;

import java.util.List;

public class MatchesService {
    private static final MatchesService INSTANCE = new MatchesService();
    private static final MatchesDao dao = MatchesDao.getInstance();

    private MatchesService() {}

    public static MatchesService getInstance() {
        return INSTANCE;
    }

    public PageResponseDto<FinishedMatchDto> getMatchesPage(int page) {
        List<FinishedMatchDto> matches = FinishedMatchMapper.INSTANCE.toDtoList(dao.findAll(page, ProjectConstants.LIMIT));
        long totalCount = getCountMatches();
        int totalPages = (int) Math.ceil((double) totalCount / (double) ProjectConstants.LIMIT);

        return PageResponseDto.<FinishedMatchDto>builder()
                .data(matches)
                .currentPage(page)
                .pageSize(ProjectConstants.LIMIT)
                .totalElements(totalCount)
                .totalPages(totalPages)
                .build();
    }

//    private String getPlayerName (int playerId) {
//        return MatchesDao.getInstance().getName(playerId);
//    }
//
    public long getCountMatches () {
        return dao.getCount();
    }
}
