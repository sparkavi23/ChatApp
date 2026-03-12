package com.chatapp.services;


import com.chatapp.models.Match;
import java.util.List;


public interface MatchingService {
Match createMatch(String userA, String userB);
boolean removeMatch(String matchId);
List<Match> getMatchesForUser(String userId);
}