package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dto.MatchDto;
import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.mapper.MatchMapper;
import com.dev.tennisscoreboard.model.Match;

import java.util.*;

public class OngoingMatchesService {
    private static final OngoingMatchesService INSTANCE = new OngoingMatchesService();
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
        //TODO в контроллере обработать исключение - возможно обернуть в своё исключение
        try {
            return MatchMapper.INSTANCE.toDto(ongoingMatches.get(id));
        } catch (NullPointerException e) {
            throw new MatchNotFoundException("No ongoing match found with id " + id);
        }
    }

    public Match getMatch(final UUID id) {
        //TODO в контроллере обработать исключение - возможно обернуть в своё исключение
        try {
            return ongoingMatches.get(id);
        } catch (NullPointerException e) {
            throw new MatchNotFoundException("No ongoing match found with id " + id);
        }
    }

    public void deleteMatch(final UUID id) {
        if (existsMatch(id)) {
            ongoingMatches.remove(id);
        }
    }

    public boolean existsMatch(final UUID id) {
        return ongoingMatches.containsKey(id);
    }
}
