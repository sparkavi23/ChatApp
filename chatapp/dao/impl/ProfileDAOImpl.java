package com.chatapp.dao.impl;

import com.chatapp.dao.ProfileDAO;
import com.chatapp.models.Profile;
import com.chatapp.utils.DBConnection;

import java.sql.*;

public class ProfileDAOImpl implements ProfileDAO {

    @Override
    public Profile getProfileByUserId(String userId) {
        String query = "SELECT * FROM profiles WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean save(Profile profile) {
        String query = "INSERT INTO profiles (profile_id, user_id, display_name, age, gender, bio, location, interests) "
                     + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, profile.getProfileId());
            stmt.setString(2, profile.getUserId());
            stmt.setString(3, profile.getDisplayName());
            stmt.setInt(4, profile.getAge());
            stmt.setString(5, profile.getGender());
            stmt.setString(6, profile.getBio());
            stmt.setString(7, profile.getLocation());
            stmt.setString(8, profile.getInterests());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Profile profile) {
        String query = "UPDATE profiles SET display_name = ?, age = ?, gender = ?, bio = ?, location = ?, interests = ? "
                     + "WHERE profile_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, profile.getDisplayName());
            stmt.setInt(2, profile.getAge());
            stmt.setString(3, profile.getGender());
            stmt.setString(4, profile.getBio());
            stmt.setString(5, profile.getLocation());
            stmt.setString(6, profile.getInterests());
            stmt.setString(7, profile.getProfileId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Profile mapRow(ResultSet rs) throws SQLException {
        Profile p = new Profile();
        p.setProfileId(rs.getString("profile_id"));
        p.setUserId(rs.getString("user_id"));
        p.setDisplayName(rs.getString("display_name"));
        p.setAge(rs.getInt("age"));
        p.setGender(rs.getString("gender"));
        p.setBio(rs.getString("bio"));
        p.setLocation(rs.getString("location"));
        p.setInterests(rs.getString("interests"));
        return p;
    }
}
