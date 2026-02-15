package com.dev.tennisscoreboard.util;

import com.dev.tennisscoreboard.exception.DataBaseConnectionException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionManager {
    private static final String URL_KEY = "db.url";
    private static final String USER_KEY = "db.user";
    private static final String PASSWORD_KEY = "db.password";

    private ConnectionManager() {
    }

    //todo реализовать connection pool
    //todo реализовать фильтр в сервлетах
    //todo реализовать библиотеку чтобы не было бойлерплейта

    public static Connection get() {
        try {
            Class.forName("org.h2.Driver");
            return DriverManager.getConnection(
                    PropertiesUtil.get(URL_KEY),
                    PropertiesUtil.get(USER_KEY),
                    PropertiesUtil.get(PASSWORD_KEY));
        } catch (SQLException e) {
            throw new DataBaseConnectionException("Database connection error", e);
        } catch (ClassNotFoundException e) {
            throw new DataBaseConnectionException("Database driver not found", e);
        } catch (Exception e) {
            throw new DataBaseConnectionException("An unexpected error occurred while initializing the driver", e);
        }
    }
}
