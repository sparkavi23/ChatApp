package com.chatapp.dao.impl;

import com.chatapp.dao.ChatRoomDAO;
import com.chatapp.models.ChatRoom;
import com.chatapp.utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChatRoomDAOImpl implements ChatRoomDAO {

    @Override
    public void addChatRoom(ChatRoom chatRoom) {
        String sql = "INSERT INTO chat_rooms (room_id, user_a, user_b, created_at) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, chatRoom.getRoomId());
            stmt.setString(2, chatRoom.getUserA());
            stmt.setString(3, chatRoom.getUserB());
            stmt.setTimestamp(4, new Timestamp(chatRoom.getCreatedAt()));
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public ChatRoom getChatRoomById(String roomId) {
        String sql = "SELECT * FROM chat_rooms WHERE room_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, roomId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<ChatRoom> getAllChatRooms() {
        List<ChatRoom> chatRooms = new ArrayList<>();
        String sql = "SELECT * FROM chat_rooms";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                chatRooms.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return chatRooms;
    }

    @Override
    public void deleteChatRoom(String roomId) {
        String sql = "DELETE FROM chat_rooms WHERE room_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, roomId);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Utility method to map DB row to ChatRoom object
    private ChatRoom mapRow(ResultSet rs) throws SQLException {
        ChatRoom room = new ChatRoom();
        room.setRoomId(rs.getString("room_id"));
        room.setUserA(rs.getString("user_a"));
        room.setUserB(rs.getString("user_b"));
        room.setCreatedAt(rs.getTimestamp("created_at").getTime());
        return room;
    }

	@Override
	public ChatRoom createChatRoom(ChatRoom chatRoom) {
		// TODO Auto-generated method stub
		return null;
	}
}
