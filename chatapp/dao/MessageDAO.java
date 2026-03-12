package com.chatapp.dao;


import com.chatapp.models.Message;
import java.util.List;


public interface MessageDAO {
boolean save(Message message);
List<Message> getMessages(String userA, String userB);
}