package com.chatapp.services;


import com.chatapp.models.ChatRoom;
import com.chatapp.models.Message;
import java.util.List;


public interface ChatService {
Message sendMessage(String senderId, String receiverId, String content);
List<Message> fetchMessages(String userA, String userB);
ChatRoom createChatRoom(String userA, String userB);
ChatRoom getChatRoom(String userA, String userB);
}