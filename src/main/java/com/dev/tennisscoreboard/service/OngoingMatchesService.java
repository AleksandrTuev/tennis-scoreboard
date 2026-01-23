package com.dev.tennisscoreboard.service;

public class OngoingMatchesService {
    private static final OngoingMatchesService INSTANCE = new OngoingMatchesService();

    private OngoingMatchesService() {}

    public static OngoingMatchesService getInstance() {
        return INSTANCE;
    }
}
