package com.test.dart.entity;

import java.util.ArrayList;
import java.util.List;

public class Player {

	private int playerNo;
	private String name;
	private List<int[]> roundScores;

	public Player(int playerNo, String name) {

		this.playerNo = playerNo;
		this.name = name;
		this.roundScores = new ArrayList<>();
	}

	public int getPlayerNo() {
		return playerNo;
	}

	public String getName() {
		return name;
	}

	public List<int[]> getRoundScores() {

		List<int[]> copy = new ArrayList<>();

		for (int[] scores : roundScores) {
			copy.add(scores.clone());
		}

		return copy;
	}

	public void addRoundScore(int[] scores) {

		if (scores == null || scores.length != 3) {

			throw new IllegalArgumentException("한 라운드에는 3개의 점수가 필요합니다.");
		}

		for (int score : scores) {

			if (score < 0 || score > 60) {

				throw new IllegalArgumentException("점수는 0 이상 60 이하이어야 합니다.");
			}
		}

		roundScores.add(scores.clone());
	}

	public int getRoundCount() {
		return roundScores.size();
	}

	public int[] getThrowScores(int roundIndex) {

		if (roundIndex < 0 || roundIndex >= roundScores.size()) {

			throw new IndexOutOfBoundsException("존재하지 않는 라운드입니다.");
		}

		return roundScores.get(roundIndex).clone();
	}

	public int getRoundScore(int roundIndex) {

		int[] scores = getThrowScores(roundIndex);

		int total = 0;

		for (int score : scores) {
			total += score;
		}

		return total;
	}

	public int getTotalScore() {

		int total = 0;

		for (int i = 0; i < roundScores.size(); i++) {

			total += getRoundScore(i);
		}

		return total;
	}

	public double getAverageScore() {

		if (roundScores.isEmpty()) {
			return 0;
		}

		return (double) getTotalScore() / roundScores.size();
	}

	public int getBestRoundNumber() {

		if (roundScores.isEmpty()) {
			return 0;
		}

		int bestRoundIndex = 0;
		int bestRoundScore = getRoundScore(0);

		for (int i = 1; i < roundScores.size(); i++) {

			int currentScore = getRoundScore(i);

			if (currentScore > bestRoundScore) {

				bestRoundScore = currentScore;
				bestRoundIndex = i;
			}
		}

		return bestRoundIndex + 1;
	}

	public int getBestRoundScore() {

		int bestRoundNumber = getBestRoundNumber();

		if (bestRoundNumber == 0) {
			return 0;
		}

		return getRoundScore(bestRoundNumber - 1);
	}

	@Override
	public String toString() {

		return String.format("%d번 %s", playerNo, name);
	}
}