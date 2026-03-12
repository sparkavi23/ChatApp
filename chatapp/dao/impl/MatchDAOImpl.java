package com.chatapp.dao.impl;

import com.chatapp.dao.MatchDAO;
import com.chatapp.models.Match;
import com.chatapp.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchDAOImpl implements MatchDAO {

    @Override
    public Match create(Match match) {
        String query = "INSERT INTO matches (match_id, user_a, user_b, matched_at) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, match.getMatchId());
            stmt.setString(2, match.getUserA());
            stmt.setString(3, match.getUserB());
            stmt.setTimestamp(4, new Timestamp(match.getMatchedAt()));

            stmt.executeUpdate();
            return match;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean delete(String matchId) {
        String query = "DELETE FROM matches WHERE match_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, matchId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Match> getMatches(String userId) {
        String query = "SELECT * FROM matches WHERE user_a = ? OR user_b = ?";
        List<Match> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);
            stmt.setString(2, userId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Match mapRow(ResultSet rs) throws SQLException {
        Match m = new Match();
        m.setMatchId(rs.getString("match_id"));
        m.setUserA(rs.getString("user_a"));
        m.setUserB(rs.getString("user_b"));
        m.setMatchedAt(rs.getTimestamp("matched_at").getTime());
        return m;
    }
}
