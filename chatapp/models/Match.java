package com.chatapp.models;

public class Match {
	private String matchId;
	private String userA;
	private String userB;
	private long matchedAt;
	public Match(String matchId, String userA, String userB, long matchedAt) {
		super();
		this.matchId = matchId;
		this.userA = userA;
		this.userB = userB;
		this.matchedAt = matchedAt;
	}
	
	public Match () {}
	
	public String getMatchId() {
		return matchId;
	}
	public void setMatchId(String matchId) {
		this.matchId = matchId;
	}
	public String getUserA() {
		return userA;
	}
	public void setUserA(String userA) {
		this.userA = userA;
	}
	public String getUserB() {
		return userB;
	}
	public void setUserB(String userB) {
		this.userB = userB;
	}
	public long getMatchedAt() {
		return matchedAt;
	}
	public void setMatchedAt(long matchedAt) {
		this.matchedAt = matchedAt;
	}
	@Override
	public String toString() {
		return "Match [matchId=" + matchId + ", userA=" + userA + ", userB=" + userB + ", matchedAt=" + matchedAt + "]";
	}
	
}
