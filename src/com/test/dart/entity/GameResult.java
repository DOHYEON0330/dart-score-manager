package com.test.dart.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GameResult {

	private DartGame game;
	private List<Player> winners;

	public GameResult(DartGame game, List<Player> winners) {

		this.game = game;
		this.winners = new ArrayList<>(winners);
	}

	public DartGame getGame() {
		return game;
	}

	public List<Player> getWinners() {
		return new ArrayList<>(winners);
	}

	public long getGameId() {
		return game.getGameId();
	}

	public LocalDateTime getPlayedAt() {
		return game.getPlayedAt();
	}
}