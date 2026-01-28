package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FinishedMatchesPersistenceDao {
    private static final FinishedMatchesPersistenceDao INSTANCE = new FinishedMatchesPersistenceDao();
    private static final String SAVE_FINISHED_MATCH = """
            INSERT INTO matches (player1, player2, winner) VALUES (?, ?, ?)""";

    private FinishedMatchesPersistenceDao() {}

    public static FinishedMatchesPersistenceDao getInstance() {
        return INSTANCE;
    }

    public void saveFinishedMatch(int player1Id, int player2id, int winnerId) {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement statement = connection.prepareStatement(SAVE_FINISHED_MATCH)) {
            statement.setInt(1, player1Id);
            statement.setInt(2, player2id);
            statement.setInt(3, winnerId);
            statement.executeUpdate();
        }catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
