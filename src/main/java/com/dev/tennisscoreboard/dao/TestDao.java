package com.dev.tennisscoreboard.dao;

import com.dev.tennisscoreboard.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TestDao {
    private static final TestDao INSTANCE = new TestDao();

    private static final String FIND_ALL = "select * from players";

    private TestDao() {
    }

    public static TestDao getInstance() {
        return INSTANCE;
    }

    public List<String> getAll() {
        try (Connection connection = ConnectionManager.get();
        PreparedStatement ps = connection.prepareStatement(FIND_ALL)) {
            ResultSet rs = ps.executeQuery();
            List<String> list = new ArrayList<>();
            while (rs.next()) {
                list.add("%s - %s".formatted(rs.getString(1), rs.getString(2)));
            }
            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
