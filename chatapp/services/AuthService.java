package com.chatapp.services;

import com.chatapp.models.User;

public interface AuthService {
	boolean login(String email, String password);
	boolean register(User user);
	void logout(String userId);

}
