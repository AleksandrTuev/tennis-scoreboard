package com.dev.tennisscoreboard.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ProjectConstants {
    static final String URL_KEY = "db.url";
    static final String USER_KEY = "db.user";
    static final String PASSWORD_KEY = "db.password";

    public static final int START_PAGE = 1;
    public static final int LIMIT = 5;
    public static final int MAX_NAME_LENGTH = 35;
    public static final int INITIAL_GAME_SCORE = 0;
}
