package com.chatapp.services.impl;


import com.chatapp.models.Match;
import com.chatapp.services.MatchingService;
import java.util.ArrayList;
import java.util.List;


public class MatchingServiceImpl implements MatchingService {


@Override
public Match createMatch(String userA, String userB) {
return new Match();
}


@Override
public boolean removeMatch(String matchId) {
return true;
}


@Override
public List<Match> getMatchesForUser(String userId) {
return new ArrayList<>();
}
}