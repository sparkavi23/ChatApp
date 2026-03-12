package com.chatapp.dao.impl;

import com.chatapp.dao.MessageDAO;
import com.chatapp.models.Message;
import com.chatapp.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAOImpl implements MessageDAO {

    @Override
    public Message sendMessage(Message message) {
        String query = "INSERT INTO messages (message_id, sender_id, receiver_id, content, timestamp) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, message.getMessageId());
            stmt.setString(2, message.getSenderId());
            stmt.setString(3, message.getReceiverId());
            stmt.setString(4, message.getContent());
            stmt.setTimestamp(5, new Timestamp(message.getTimestamp()));

            stmt.executeUpdate();
            return message;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Message> getMessagesBetweenUsers(String userA, String userB) {
        String query = "SELECT * FROM messages WHERE (sender_id = ? AND receiver_id = ?) OR (sender_id = ? AND receiver_id = ?) ORDER BY timestamp ASC";
        List<Message> messages = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userA);
            stmt.setString(2, userB);
            stmt.setString(3, userB);
            stmt.setString(4, userA);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                messages.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return messages;
    }

    @Override
    public boolean deleteMessage(String messageId) {
        String query = "DELETE FROM messages WHERE message_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, messageId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Message mapRow(ResultSet rs) throws SQLException {
        Message m = new Message();
        m.setMessageId(rs.getString("message_id"));
        m.setSenderId(rs.getString("sender_id"));
        m.setReceiverId(rs.getString("receiver_id"));
        m.setContent(rs.getString("content"));
        m.setTimestamp(rs.getTimestamp("timestamp").getTime());
        return m;
    }
}
