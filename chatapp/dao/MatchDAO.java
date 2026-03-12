package com.chatapp.dao;


import com.chatapp.models.Match;
import java.util.List;


public interface MatchDAO {
Match create(Match match);
boolean delete(String matchId);
List<Match> getMatches(String userId);
}