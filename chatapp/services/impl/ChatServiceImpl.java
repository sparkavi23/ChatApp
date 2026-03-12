package com.chatapp.services.impl;


import com.chatapp.models.ChatRoom;
import com.chatapp.models.Message;
import com.chatapp.services.ChatService;
import java.util.ArrayList;
import java.util.List;


public class ChatServiceImpl implements ChatService {


@Override
public Message sendMessage(String senderId, String receiverId, String content) {
return new Message();
}


@Override
public List<Message> fetchMessages(String userA, String userB) {
return new ArrayList<>();
}


@Override
public ChatRoom createChatRoom(String userA, String userB) {
return new ChatRoom();
}


@Override
public ChatRoom getChatRoom(String userA, String userB) {
return new ChatRoom();
}
}