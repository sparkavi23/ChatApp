package com.chatapp.dao;

import com.chatapp.models.ChatRoom;
import java.util.List;

public interface ChatRoomDAO {

    // Create a new chat room and return it
    ChatRoom createChatRoom(ChatRoom chatRoom);

    // Fetch a chat room by its unique ID
    ChatRoom getChatRoomById(String chatRoomId);

    // Fetch all chat rooms
    List<ChatRoom> getAllChatRooms();

    // Delete a chat room by its ID
    void deleteChatRoom(String chatRoomId);

	void addChatRoom(ChatRoom chatRoom);
}
