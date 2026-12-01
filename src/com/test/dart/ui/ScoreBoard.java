package com.test.dart.ui;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.test.dart.entity.DartGame;
import com.test.dart.entity.GameResult;
import com.test.dart.entity.Player;
import com.test.dart.service.ScoreService;

public class ScoreBoard {

	private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	private ScoreService scoreService;

	public ScoreBoard(ScoreService scoreService) {

		this.scoreService = scoreService;
	}

	public void printRoundResult(DartGame game, int roundNumber) {

		int roundIndex = roundNumber - 1;

		System.out.println();
		System.out.printf("===== %d라운드 결과 =====%n", roundNumber);

		for (Player player : game.getPlayers()) {

			int[] scores = player.getThrowScores(roundIndex);

			System.out.printf("%d번 %s: %d + %d + %d = %d점%n", player.getPlayerNo(), player.getName(), scores[0],
					scores[1], scores[2], player.getRoundScore(roundIndex));
		}
	}

	public void printCurrentScores(DartGame game, int roundNumber) {

		int roundIndex = roundNumber - 1;

		System.out.println();
		System.out.println("[현재 누적 점수]");

		for (Player player : game.getPlayers()) {

			int cumulativeScore = scoreService.calculateCumulativeScore(player, roundIndex);

			System.out.printf("%d번 %s: %d점%n", player.getPlayerNo(), player.getName(), cumulativeScore);
		}
	}

	public void printRoundRanking(DartGame game, int roundNumber) {

		int roundIndex = roundNumber - 1;

		List<Player> ranking = scoreService.createRoundRanking(game.getPlayers(), roundIndex);

		System.out.println();
		System.out.printf("[%d라운드 종료 현재 순위]%n", roundNumber);

		for (int i = 0; i < ranking.size(); i++) {

			Player player = ranking.get(i);

			int rank = scoreService.getRoundRank(ranking, i, roundIndex);

			int cumulativeScore = scoreService.calculateCumulativeScore(player, roundIndex);

			System.out.printf("%d위 %d번 %s: %d점%n", rank, player.getPlayerNo(), player.getName(), cumulativeScore);
		}
	}

	public void printFinalResult(GameResult result) {

		System.out.println();
		System.out.println("========== 최종 경기 결과 ==========");

		printGameInformation(result);
		printPlayerStatistics(result);
		printFinalRanking(result);
		printWinners(result);

		System.out.println("===================================");
	}

	public void printGameResult(GameResult result) {

		System.out.println();
		System.out.println("-----------------------------------");

		printGameInformation(result);
		printPlayerStatistics(result);
		printFinalRanking(result);
		printWinners(result);
	}

	public void printGameResults(List<GameResult> results) {

		if (results == null || results.isEmpty()) {

			System.out.println("조회된 경기 기록이 없습니다.");

			return;
		}

		System.out.printf("총 %d건의 경기 기록이 있습니다.%n", results.size());

		for (GameResult result : results) {
			printGameResult(result);
		}
	}

	private void printGameInformation(GameResult result) {

		DartGame game = result.getGame();

		System.out.printf("게임 ID: %d%n", game.getGameId());

		System.out.printf("경기 일시: %s%n", game.getPlayedAt().format(DATE_TIME_FORMAT));

		System.out.printf("라운드 수: %d%n", game.getRoundCount());
	}

	private void printPlayerStatistics(GameResult result) {

		System.out.println();
		System.out.println("[선수별 결과]");

		for (Player player : result.getGame().getPlayers()) {

			System.out.printf("%d번 %s%n", player.getPlayerNo(), player.getName());

			for (int i = 0; i < player.getRoundCount(); i++) {

				int[] scores = player.getThrowScores(i);

				System.out.printf("  %d라운드: %d, %d, %d = %d점%n", i + 1, scores[0], scores[1], scores[2],
						player.getRoundScore(i));
			}

			System.out.printf("  총점: %d점%n", player.getTotalScore());

			System.out.printf("  평균: %.2f점%n", player.getAverageScore());

			System.out.printf("  최고 라운드: %d라운드 (%d점)%n", player.getBestRoundNumber(), player.getBestRoundScore());
		}
	}

	private void printFinalRanking(GameResult result) {

		List<Player> ranking = scoreService.createFinalRanking(result.getGame().getPlayers());

		System.out.println();
		System.out.println("[최종 순위]");

		for (int i = 0; i < ranking.size(); i++) {

			Player player = ranking.get(i);

			int rank = scoreService.getFinalRank(ranking, i);

			System.out.printf("%d위 %d번 %s: %d점%n", rank, player.getPlayerNo(), player.getName(), player.getTotalScore());
		}
	}

	private void printWinners(GameResult result) {

		List<Player> winners = result.getWinners();

		System.out.println();
		System.out.println("[승자]");

		if (winners.size() > 1) {

			System.out.println("공동 승자입니다.");
		}

		for (Player winner : winners) {

			System.out.printf("%d번 %s (%d점)%n", winner.getPlayerNo(), winner.getName(), winner.getTotalScore());
		}
	}
}