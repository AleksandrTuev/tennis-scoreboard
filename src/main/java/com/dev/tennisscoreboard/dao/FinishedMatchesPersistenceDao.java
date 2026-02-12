package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.exception.DaoException;
import com.dev.tennisscoreboard.exception.DataBaseConnectionException;
import com.dev.tennisscoreboard.model.FinishedMatch;
import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

public class FinishedMatchesPersistenceDao {
    private static final FinishedMatchesPersistenceDao INSTANCE = new FinishedMatchesPersistenceDao();
    private static final String SAVE_FINISHED_MATCH = """
            INSERT INTO matches (id, player1, player2, winner) VALUES (?, ?, ?, ?)""";
    private static final String FIND_FINISHED_MATCH_BY_UUID = """
            SELECT m.id,
                   p1.id as p1_id, p1.name as p1_name,
                   p2.id as p2_id, p2.name as p2_name,
                   winner.id as winner_id, winner.name as winner_name
            FROM matches as m
            JOIN players as p1 ON m.player1 = p1.id
            JOIN players as p2 ON m.player2 = p2.id
            JOIN players as winner ON m.winner = winner.id
            WHERE m.id = ?""";

    private FinishedMatchesPersistenceDao() {}

    public static FinishedMatchesPersistenceDao getInstance() {
        return INSTANCE;
    }

    public void saveFinishedMatch(UUID uuid, int player1Id, int player2id, int winnerId) {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement statement = connection.prepareStatement(SAVE_FINISHED_MATCH)) {
            statement.setObject(1, uuid);
            statement.setInt(2, player1Id);
            statement.setInt(3, player2id);
            statement.setInt(4, winnerId);
            statement.executeUpdate();
        }catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<FinishedMatch> findFinishedMatchByUuid(UUID uuid) {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement preparedStatement = connection.prepareStatement(FIND_FINISHED_MATCH_BY_UUID)) {
            preparedStatement.setObject(1, uuid);
            ResultSet resultSet = preparedStatement.executeQuery();

            //todo написать маппер
            if (resultSet.next()) {
                Player player1 = new Player(resultSet.getInt("p1_id"), resultSet.getString("p1_name"));
                Player player2 = new Player(resultSet.getInt("p2_id"), resultSet.getString("p2_name"));
                Player winner = new Player(resultSet.getInt("winner_id"), resultSet.getString("winner_name"));

                return Optional.of(new FinishedMatch(
                        resultSet.getObject(1, UUID.class),
                        player1,
                        player2,
                        winner
                ));
            }
        } catch (SQLException | DataBaseConnectionException e) {
            throw new DaoException("cannot open DB connection", e);
        }
        return Optional.empty();
    }

}
