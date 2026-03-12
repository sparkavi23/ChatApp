package com.chatapp.dao;


import com.chatapp.models.User;


public interface UserDAO {
User findByEmail(String email);
User findById(String userId);
boolean save(User user);
boolean update(User user);
boolean delete(String userId);
}