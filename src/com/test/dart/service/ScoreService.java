package com.test.dart.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.test.dart.entity.Player;

public class ScoreService {

	public int calculateCumulativeScore(Player player, int roundIndex) {

		int total = 0;

		for (int i = 0; i <= roundIndex; i++) {

			total += player.getRoundScore(i);
		}

		return total;
	}

	public List<Player> createRoundRanking(List<Player> players, int roundIndex) {

		List<Player> ranking = new ArrayList<>(players);

		ranking.sort((player1, player2) -> {

			int score1 = calculateCumulativeScore(player1, roundIndex);

			int score2 = calculateCumulativeScore(player2, roundIndex);

			if (score1 != score2) {

				return Integer.compare(score2, score1);
			}

			return Integer.compare(player1.getPlayerNo(), player2.getPlayerNo());
		});

		return ranking;
	}

	public List<Player> createFinalRanking(List<Player> players) {

		List<Player> ranking = new ArrayList<>(players);

		ranking.sort(Comparator.comparingInt(Player::getTotalScore).reversed().thenComparingInt(Player::getPlayerNo));

		return ranking;
	}

	public int getRoundRank(List<Player> ranking, int index, int roundIndex) {

		if (index == 0) {
			return 1;
		}

		Player current = ranking.get(index);
		Player previous = ranking.get(index - 1);

		int currentScore = calculateCumulativeScore(current, roundIndex);

		int previousScore = calculateCumulativeScore(previous, roundIndex);

		if (currentScore == previousScore) {

			return getRoundRank(ranking, index - 1, roundIndex);
		}

		return index + 1;
	}

	public int getFinalRank(List<Player> ranking, int index) {

		if (index == 0) {
			return 1;
		}

		Player current = ranking.get(index);
		Player previous = ranking.get(index - 1);

		if (current.getTotalScore() == previous.getTotalScore()) {

			return getFinalRank(ranking, index - 1);
		}

		return index + 1;
	}

	public List<Player> determineWinners(List<Player> players) {

		List<Player> winners = new ArrayList<>();

		if (players == null || players.isEmpty()) {

			return winners;
		}

		int highestScore = players.get(0).getTotalScore();

		for (Player player : players) {

			if (player.getTotalScore() > highestScore) {

				highestScore = player.getTotalScore();
			}
		}

		for (Player player : players) {

			if (player.getTotalScore() == highestScore) {

				winners.add(player);
			}
		}

		return winners;
	}
}