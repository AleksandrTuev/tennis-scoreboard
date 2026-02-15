package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.util.ConnectionManager;

import java.sql.*;
import java.util.Optional;

public class NewMatchDao {
    private static final NewMatchDao INSTANCE = new NewMatchDao();

    private static final String SAVE_PLAYER = """
            INSERT INTO players(name) VALUES (?)""";
    private static final String FIND_BY_NAME = """
            SELECT id, name FROM players WHERE name=?""";

    private NewMatchDao() {}

    public static NewMatchDao getInstance() {
        return INSTANCE;
    }

    public int savePlayer(String name) {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement preparedStatement = connection.prepareStatement(SAVE_PLAYER, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, name);
            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            return resultSet.getInt(1);

        } catch (SQLException e) {
            throw new RuntimeException("Error saving new player", e);
        }
    }

    public Optional<Player> findByName(String name) {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_NAME)) {
            preparedStatement.setString(1, name);

            ResultSet resultSet = preparedStatement.executeQuery();
            return Optional.of(new Player(resultSet.getInt("id"), resultSet.getString("name")));

        } catch (SQLException e) {
            throw new RuntimeException("Error finding player by name", e);
        }
    }
}