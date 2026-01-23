package com.dev.tennisscoreboard.service;

public class FinishedMatchesPersistenceService {
    private static final FinishedMatchesPersistenceService INSTANCE = new FinishedMatchesPersistenceService();

    private FinishedMatchesPersistenceService() {}

    public static FinishedMatchesPersistenceService getInstance() {
        return INSTANCE;
    }
}
