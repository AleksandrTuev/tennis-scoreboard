package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.util.ConnectionManager;

import java.sql.*;

public class NewMatchDao {
    private static final NewMatchDao INSTANCE = new NewMatchDao();

    private static final String CREATE_PLAYER = """
            insert into players(name) values(?)""";

    private NewMatchDao() {}

    public static NewMatchDao getInstance() {
        return INSTANCE;
    }

    public int createPlayer(final String name) {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement preparedStatement = connection.prepareStatement(CREATE_PLAYER, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, name);
            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            int id = 0;

            while (resultSet.next()) {
                id = resultSet.getInt(1);
                break;
            }
            return id;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}