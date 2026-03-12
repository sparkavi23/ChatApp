package com.chatapp.services;


import com.chatapp.models.Profile;


public interface ProfileService {
Profile getProfile(String userId);
boolean updateProfile(Profile profile);
}