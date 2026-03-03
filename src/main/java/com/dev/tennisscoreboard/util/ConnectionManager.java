package com.dev.tennisscoreboard.util;

import com.dev.tennisscoreboard.exception.DataBaseConnectionException;
import lombok.experimental.UtilityClass;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static com.dev.tennisscoreboard.util.ProjectConstants.*;

@UtilityClass
public final class ConnectionManager {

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
