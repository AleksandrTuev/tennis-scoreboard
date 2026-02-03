package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.MatchesDao;

import java.util.ArrayList;
import java.util.List;

public class MatchesService {
    private static final MatchesService INSTANCE = new MatchesService();

    private MatchesService() {}

    public static MatchesService getInstance() {
        return INSTANCE;
    }

    public List<String[]> getMatches(int page) {
        List<int[]> matches = MatchesDao.getInstance().getMatches(page);
        List<String[]> matchesList = new ArrayList<>();
        for (int[] match : matches) {
            matchesList.add(new String[] {getPlayerName(match[0]), getPlayerName(match[1]), getPlayerName(match[2])});
        }
        return matchesList;
    }

    private String getPlayerName (int playerId) {
        return MatchesDao.getInstance().getName(playerId);
    }

    public int getCountMatches () {
        return MatchesDao.getInstance().getCount();
    }
}
