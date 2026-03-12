package com.chatapp.models;

public class Profile {
	private String profileId;
	private String userId;
	private String displayName;
	private int age;
	private String gender;
	private String bio;
	private String location;
	private String interests;
	
	public Profile(String profileId, String userId, String displayName, int age, String gender, String bio,
			String location, String interests) {
		super();
		this.profileId = profileId;
		this.userId = userId;
		this.displayName = displayName;
		this.age = age;
		this.gender = gender;
		this.bio = bio;
		this.location = location;
		this.interests = interests;
	}
	
	public Profile() { }

	public String getProfileId() {
		return profileId;
	}

	public void setProfileId(String profileId) {
		this.profileId = profileId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getInterests() {
		return interests;
	}

	public void setInterests(String interests) {
		this.interests = interests;
	}

	@Override
	public String toString() {
		return "Profile [profileId=" + profileId + ", userId=" + userId + ", displayName=" + displayName + ", age="
				+ age + ", gender=" + gender + ", bio=" + bio + ", location=" + location + ", interests=" + interests
				+ "]";
	}
	
}
