package com.test.dart.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DartGame {

	private long gameId;
	private LocalDateTime playedAt;
	private int roundCount;
	private List<Player> players;

	public DartGame(long gameId, int roundCount, List<Player> players) {

		this(gameId, LocalDateTime.now(), roundCount, players);
	}

	public DartGame(long gameId, LocalDateTime playedAt, int roundCount, List<Player> players) {

		this.gameId = gameId;
		this.playedAt = playedAt;
		this.roundCount = roundCount;
		this.players = new ArrayList<>(players);
	}

	public long getGameId() {
		return gameId;
	}

	public LocalDateTime getPlayedAt() {
		return playedAt;
	}

	public int getRoundCount() {
		return roundCount;
	}

	public List<Player> getPlayers() {
		return new ArrayList<>(players);
	}
}