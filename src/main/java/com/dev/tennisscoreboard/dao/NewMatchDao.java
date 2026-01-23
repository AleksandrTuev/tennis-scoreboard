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

    public Optional<Player> findByName(String name) {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_NAME)) {
            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();

            Optional<Player> player = Optional.empty();
            if (resultSet.next()) {
                player = Optional.of(new Player(resultSet.getInt("id"), resultSet.getString("name")));
            }
            return player;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}