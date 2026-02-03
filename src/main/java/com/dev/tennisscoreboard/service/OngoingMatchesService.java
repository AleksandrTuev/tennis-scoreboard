package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.model.Match;

import java.util.*;

public class OngoingMatchesService {
    private static final OngoingMatchesService INSTANCE = new OngoingMatchesService();
    private static Map<UUID, Match> ongoingMatches;
    private static List<String> result;

    private OngoingMatchesService() {}

    static {
        ongoingMatches = new HashMap<>();
        result = new ArrayList<>();
    }

    public static OngoingMatchesService getInstance() {
        return INSTANCE;
    }

    public void saveMatch(final Match match) {
        ongoingMatches.put(match.getId(), match);
    }

    public Match getMatch(final UUID id) {
        return ongoingMatches.get(id);
    }

    public void deleteMatch(final UUID id) {
        ongoingMatches.remove(id);
    }

    public boolean existsMatch(final UUID id) {
        return ongoingMatches.containsKey(id);
    }

    public List<String> getResult() {
        return result;
    }

    public void setScore(int playerOneScore, int playerTwoScore) {
        result.add("%d - %d".formatted(playerOneScore, playerTwoScore));
    }
}
