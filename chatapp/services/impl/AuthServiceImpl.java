package com.chatapp.services.impl;


import com.chatapp.models.User;
import com.chatapp.services.AuthService;


public class AuthServiceImpl implements AuthService {
@Override
public boolean login(String email, String password) {
return true;
}


@Override
public boolean register(User user) {
return true;
}


@Override
public void logout(String userId) {
}
}