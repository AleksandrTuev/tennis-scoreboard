package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.util.ConnectionManager;
import com.dev.tennisscoreboard.util.ProjectConstants;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchesDao {
    private static final MatchesDao INSTANCE = new MatchesDao();

    private static final String FIND_MATCHES = """
        SELECT id, player1, player2, winner
        FROM matches
        ORDER BY id DESC
        LIMIT ?
        OFFSET ?
        """;

    private static final String FIND_PLAYER_BY_ID = """
            SELECT name 
            FROM players 
            WHERE id = ?""";

    private static final String GET_COUNT = """
            SELECT COUNT(*) FROM matches""";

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

    public List<int[]> getMatches(int pageNumber) {
        //todo возвращать MatchScoreModel
        List<int[]> matches = new ArrayList<>();

        try (Connection connection = ConnectionManager.get();
             PreparedStatement statement = connection.prepareStatement(FIND_MATCHES)) {
            statement.setInt(1, ProjectConstants.LIMIT);
            statement.setInt(2, (pageNumber - 1) * ProjectConstants.LIMIT);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                matches.add(new int[]{
                        resultSet.getInt("player1"),
                        resultSet.getInt("player2"),
                        resultSet.getInt("winner")});
            }
            return matches;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int getCount() {
        try(Connection connection = ConnectionManager.get();
        PreparedStatement statement = connection.prepareStatement(GET_COUNT)) {
             ResultSet resultSet = statement.executeQuery();
             resultSet.next();
             return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
//
//        try (Connection connection = ConnectionManager.get();
//        PreparedStatement statement = connection.prepareStatement(FIND_ALL)) {
//            ResultSet resultSet = statement.executeQuery();
//            while (resultSet.next()) {
//                matches.add(new int[]{
//                        resultSet.getInt("player1"),
//                        resultSet.getInt("player2"),
//                        resultSet.getInt("winner")});
//                }
//            return matches;
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}