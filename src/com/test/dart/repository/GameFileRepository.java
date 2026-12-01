package com.test.dart.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.test.dart.entity.DartGame;
import com.test.dart.entity.GameResult;
import com.test.dart.entity.Player;

public class GameFileRepository {

	private Path dataDirectory;
	private Path dataFile;

	public GameFileRepository() {

		Path projectDirectory = Paths.get(System.getProperty("user.dir"));

		this.dataDirectory = projectDirectory.resolve("data");

		this.dataFile = dataDirectory.resolve("dart_games.txt");

		createDataFile();
	}

	private void createDataFile() {

		try {

			Files.createDirectories(dataDirectory);

			if (Files.notExists(dataFile)) {

				Files.createFile(dataFile);
			}

		} catch (IOException e) {

			System.out.println("데이터 파일 생성 실패: " + e.getMessage());
		}
	}

	public boolean save(GameResult result) {

		try (BufferedWriter writer = Files.newBufferedWriter(dataFile, StandardCharsets.UTF_8,
				StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {

			DartGame game = result.getGame();

			writer.write(String.format("GAME|%d|%s|%d", game.getGameId(), game.getPlayedAt(), game.getRoundCount()));

			writer.newLine();

			for (Player player : game.getPlayers()) {

				writer.write(String.format("PLAYER|%d|%s|%s", player.getPlayerNo(), player.getName(),
						createScoreText(player)));

				writer.newLine();
			}

			for (Player winner : result.getWinners()) {

				writer.write(String.format("WINNER|%d|%s", winner.getPlayerNo(), winner.getName()));

				writer.newLine();
			}

			writer.write("END");
			writer.newLine();

			return true;

		} catch (IOException e) {

			System.out.println("경기 결과 저장 실패: " + e.getMessage());

			return false;
		}
	}

	private String createScoreText(Player player) {

		StringBuilder builder = new StringBuilder();

		List<int[]> roundScores = player.getRoundScores();

		for (int i = 0; i < roundScores.size(); i++) {

			int[] scores = roundScores.get(i);

			for (int j = 0; j < scores.length; j++) {

				builder.append(scores[j]);

				if (j < scores.length - 1) {
					builder.append(",");
				}
			}

			if (i < roundScores.size() - 1) {
				builder.append("/");
			}
		}

		return builder.toString();
	}

	public List<GameResult> findAll() {

		List<GameResult> results = new ArrayList<>();

		if (Files.notExists(dataFile)) {
			return results;
		}

		try (BufferedReader reader = Files.newBufferedReader(dataFile, StandardCharsets.UTF_8)) {

			String line;

			long gameId = 0;
			LocalDateTime playedAt = null;
			int roundCount = 0;

			List<Player> players = new ArrayList<>();

			Set<Integer> winnerNumbers = new HashSet<>();

			boolean readingGame = false;

			while ((line = reader.readLine()) != null) {

				line = line.trim();

				if (line.isEmpty()) {
					continue;
				}

				try {

					if (line.startsWith("GAME|")) {

						String[] values = line.split("\\|");

						gameId = Long.parseLong(values[1]);

						playedAt = LocalDateTime.parse(values[2]);

						roundCount = Integer.parseInt(values[3]);

						players = new ArrayList<>();

						winnerNumbers = new HashSet<>();

						readingGame = true;

					} else if (line.startsWith("PLAYER|") && readingGame) {

						String[] values = line.split("\\|", -1);

						int playerNo = Integer.parseInt(values[1]);

						String playerName = values[2];

						Player player = new Player(playerNo, playerName);

						addRoundScores(player, values[3]);

						players.add(player);

					} else if (line.startsWith("WINNER|") && readingGame) {

						String[] values = line.split("\\|");

						int winnerNo = Integer.parseInt(values[1]);

						winnerNumbers.add(winnerNo);

					} else if (line.equals("END") && readingGame) {

						List<Player> winners = findWinners(players, winnerNumbers);

						if (winners.isEmpty()) {

							winners = calculateWinners(players);
						}

						DartGame game = new DartGame(gameId, playedAt, roundCount, players);

						results.add(new GameResult(game, winners));

						readingGame = false;
					}

				} catch (Exception e) {

					System.out.println("일부 경기 기록을 읽지 못했습니다: " + line);

					readingGame = false;
				}
			}

		} catch (IOException e) {

			System.out.println("경기 기록 조회 실패: " + e.getMessage());
		}

		return results;
	}

	private void addRoundScores(Player player, String scoreText) {

		if (scoreText == null || scoreText.isEmpty()) {

			return;
		}

		String[] rounds = scoreText.split("/");

		for (String round : rounds) {

			String[] values = round.split(",");

			if (values.length != 3) {

				throw new IllegalArgumentException("잘못된 점수 형식입니다.");
			}

			int[] scores = new int[3];

			for (int i = 0; i < values.length; i++) {

				scores[i] = Integer.parseInt(values[i]);
			}

			player.addRoundScore(scores);
		}
	}

	private List<Player> findWinners(List<Player> players, Set<Integer> winnerNumbers) {

		List<Player> winners = new ArrayList<>();

		for (Player player : players) {

			if (winnerNumbers.contains(player.getPlayerNo())) {

				winners.add(player);
			}
		}

		return winners;
	}

	private List<Player> calculateWinners(List<Player> players) {

		List<Player> winners = new ArrayList<>();

		if (players.isEmpty()) {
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

	public GameResult findByGameId(long gameId) {

		for (GameResult result : findAll()) {

			if (result.getGameId() == gameId) {

				return result;
			}
		}

		return null;
	}

	public List<GameResult> findByDate(LocalDate date) {

		List<GameResult> results = new ArrayList<>();

		for (GameResult result : findAll()) {

			if (result.getGame().getPlayedAt().toLocalDate().equals(date)) {

				results.add(result);
			}
		}

		return results;
	}

	public List<GameResult> findLatest() {

		List<GameResult> results = findAll();

		results.sort(new Comparator<GameResult>() {

			@Override
			public int compare(GameResult result1, GameResult result2) {

				return result2.getPlayedAt().compareTo(result1.getPlayedAt());
			}
		});

		return results;
	}

	public long getNextGameId() {

		long maxGameId = 0;

		for (GameResult result : findAll()) {

			if (result.getGameId() > maxGameId) {

				maxGameId = result.getGameId();
			}
		}

		return maxGameId + 1;
	}

	public String getDataFilePath() {

		return dataFile.toAbsolutePath().toString();
	}
}