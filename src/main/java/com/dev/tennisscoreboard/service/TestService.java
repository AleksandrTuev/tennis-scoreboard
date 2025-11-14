package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.TestDao;

import java.util.List;

public class TestService {
    private static final TestService INSTANCE = new TestService();

    private final TestDao testDao = TestDao.getInstance();

    private TestService() {
    }

    public static TestService getInstance() {
        return INSTANCE;
    }

    public List<String> getAll() {
        return testDao.getAll();
    }

}
