package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.exception.DaoException;
import com.dev.tennisscoreboard.exception.DataBaseConnectionException;
import com.dev.tennisscoreboard.model.FinishedMatch;
import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.util.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MatchesDao {
    private static final MatchesDao INSTANCE = new MatchesDao();

    private static final String FIND_MATCHES = """
        SELECT
            m.id,
            p1.id as p1_id, p1.name as p1_name,
            p2.id as p2_id, p2.name as p2_name,
            winner.id as winner_id, winner.name as winner_name
        FROM matches as m
        JOIN players as p1 ON m.player1 = p1.id
        JOIN players as p2 ON m.player2 = p2.id
        JOIN players as winner ON m.winner = winner.id
        ORDER BY m.id DESC
        LIMIT ?
        OFFSET ?
        """;

    private static final String FIND_PLAYER_BY_ID = """
            SELECT name 
            FROM players 
            WHERE id = ?""";

    private static final String GET_COUNT = """
            SELECT COUNT(*) as count
            FROM matches""";

    private MatchesDao() {}

    public static MatchesDao getInstance() {
        return INSTANCE;
    }

    public String getName(int playerId) {
        String playerName = "";
        try (Connection connection = ConnectionManager.get();
        PreparedStatement statement = connection.prepareStatement(FIND_PLAYER_BY_ID)) {
            statement.setInt(1, playerId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                playerName = resultSet.getString(1); //todo возвращать Optional
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return playerName;
    }

    public List<FinishedMatch> findAll(int pageNumber, int limit) {
        List<FinishedMatch> matches = new ArrayList<>();

        try (Connection connection = ConnectionManager.get();
             PreparedStatement statement = connection.prepareStatement(FIND_MATCHES)) {
            statement.setInt(1, limit);
            statement.setInt(2, (pageNumber - 1) * limit);
            ResultSet resultSet = statement.executeQuery();


            while (resultSet.next()) {
                Player player1 = new Player(
                        resultSet.getInt("p1_id"), resultSet.getString("p1_name"));
                Player player2 = new Player(
                        resultSet.getInt("p2_id"), resultSet.getString("p2_name"));
                Player winner = new Player(
                        resultSet.getInt("winner_id"), resultSet.getString("winner_name"));

                matches.add(new FinishedMatch(
                        resultSet.getObject("id", UUID.class),
                        player1,
                        player2,
                        winner
                ));
            }
            return matches;
        } catch (SQLException e) {
            throw new DaoException("Error while fetching matches", e);
        } catch (DataBaseConnectionException e) {
            throw new DaoException("cannot open DB connection", e);
        }
    }

    public long getCount() {
        try(Connection connection = ConnectionManager.get();
        PreparedStatement statement = connection.prepareStatement(GET_COUNT)) {
             ResultSet resultSet = statement.executeQuery();
             resultSet.next();
             return resultSet.getInt("count");
        } catch (SQLException | DataBaseConnectionException e) {
            throw new DaoException("cannot open DB connection", e);
        }
    }
}