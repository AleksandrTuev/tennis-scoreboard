package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.model.Match;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class OngoingMatchesService {
    private static final OngoingMatchesService INSTANCE = new OngoingMatchesService();
    private static Map<UUID, Match> ongoingMatches;

    private OngoingMatchesService() {}

    static {
        ongoingMatches = new HashMap<>();
    }

    public static OngoingMatchesService getInstance() {
        return INSTANCE;
    }

    public void saveMatch(final Match match) {
        ongoingMatches.put(match.getId(), match);
    }
}
