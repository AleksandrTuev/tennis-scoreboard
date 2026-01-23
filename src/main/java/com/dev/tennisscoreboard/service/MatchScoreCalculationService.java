package com.dev.tennisscoreboard.service;

public class MatchScoreCalculationService {
    private static final MatchScoreCalculationService INSTANCE = new MatchScoreCalculationService();

    private MatchScoreCalculationService() {}

    public static MatchScoreCalculationService getInstance() {
        return INSTANCE;
    }
}
