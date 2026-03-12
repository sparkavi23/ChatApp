package com.chatapp.dao;


import com.chatapp.models.Profile;


public interface ProfileDAO {
Profile getProfileByUserId(String userId);
boolean save(Profile profile);
boolean update(Profile profile);
}