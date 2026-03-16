package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dto.MatchDto;
import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.mapper.MatchMapper;
import com.dev.tennisscoreboard.model.Match;

import java.util.*;

public class OngoingMatchesService {
    private static final OngoingMatchesService INSTANCE = new OngoingMatchesService();
    private static final MatchScoreCalculationService matchScoreCalculationService
            = MatchScoreCalculationService.getInstance();
    private static final Map<UUID, Match> ongoingMatches;

    private OngoingMatchesService() {}

    static {
        ongoingMatches = new HashMap<>();
    }

    public static OngoingMatchesService getInstance() {
        return INSTANCE;
    }

    public void saveMatch(final Match match) {
        ongoingMatches.put(match.getUuid(), match);
    }

    public MatchDto getMatchDto(final UUID id) {
        try {
            return MatchMapper.INSTANCE.toDto(ongoingMatches.get(id));
        } catch (NullPointerException e) {
            throw new MatchNotFoundException("No ongoing match found with id " + id, e);
        }
    }

    public Match getMatch(final UUID id) {
        try {
            return ongoingMatches.get(id);
        } catch (NullPointerException e) {
            throw new MatchNotFoundException("No ongoing match found with id " + id, e);
        }
    }

    public MatchDto deleteMatch(final UUID uuid) {
        if (existsMatch(uuid)) {
            return MatchMapper.INSTANCE.toDto(ongoingMatches.remove(uuid));
        } else {
            throw new MatchNotFoundException("No ongoing match found with id " + uuid);
        }
    }

    public boolean isMatchOver() {
        return matchScoreCalculationService.isMatchOver();
    }

    public void updateMatch(final UUID uuid, int playerId) {
        Match match = ongoingMatches.get(uuid);
        matchScoreCalculationService.calculateMatchScore(match, playerId);
    }

    public boolean existsMatch(final UUID id) {
        return ongoingMatches.containsKey(id);
    }
}
