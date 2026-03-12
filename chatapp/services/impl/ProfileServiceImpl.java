package com.chatapp.services.impl;

import com.chatapp.models.Profile;
import com.chatapp.services.ProfileService;


public class ProfileServiceImpl implements ProfileService {
@Override
public Profile getProfile(String userId) {
	return new Profile();
}


@Override
public boolean updateProfile(Profile profile) {
return true;
}
}