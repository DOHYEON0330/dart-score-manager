package com.test.dart.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.test.dart.entity.DartGame;
import com.test.dart.entity.GameResult;
import com.test.dart.entity.Player;
import com.test.dart.repository.GameFileRepository;
import com.test.dart.ui.ConsoleView;
import com.test.dart.ui.ScoreBoard;
import com.test.dart.util.InputHelper;

public class DartGameService {

	private InputHelper inputHelper;
	private GameFileRepository repository;
	private ScoreService scoreService;
	private ConsoleView consoleView;
	private ScoreBoard scoreBoard;

	public DartGameService(InputHelper inputHelper, GameFileRepository repository, ScoreService scoreService,
			ConsoleView consoleView, ScoreBoard scoreBoard) {

		this.inputHelper = inputHelper;
		this.repository = repository;
		this.scoreService = scoreService;
		this.consoleView = consoleView;
		this.scoreBoard = scoreBoard;
	}

	public void startGame() {

		consoleView.printNewGameTitle();

		int playerCount = inputHelper.inputPlayerCount();

		List<Player> players = createPlayers(playerCount);

		int roundCount = inputHelper.inputRoundCount();

		long gameId = repository.getNextGameId();

		DartGame game = new DartGame(gameId, roundCount, players);

		consoleView.printGameStart(gameId);

		playGame(game);

		List<Player> winners = scoreService.determineWinners(game.getPlayers());

		GameResult result = new GameResult(game, winners);

		scoreBoard.printFinalResult(result);

		boolean saved = repository.save(result);

		if (saved) {

			consoleView.printSaveSuccess(repository.getDataFilePath());

		} else {

			consoleView.printSaveFailure();
		}
	}

	private List<Player> createPlayers(int playerCount) {

		List<Player> players = new ArrayList<>();

		for (int playerNo = 1; playerNo <= playerCount; playerNo++) {

			String name = inputHelper.inputPlayerName(playerNo);

			Player player = new Player(playerNo, name);

			players.add(player);
		}

		return players;
	}

	private void playGame(DartGame game) {

		for (int roundNumber = 1; roundNumber <= game.getRoundCount(); roundNumber++) {

			consoleView.printRoundStart(roundNumber);

			inputRoundScores(game);

			scoreBoard.printRoundResult(game, roundNumber);

			scoreBoard.printCurrentScores(game, roundNumber);

			scoreBoard.printRoundRanking(game, roundNumber);
		}
	}

	private void inputRoundScores(DartGame game) {

		for (Player player : game.getPlayers()) {

			consoleView.printPlayerScoreInputTitle(player.getPlayerNo(), player.getName());

			int[] scores = new int[3];

			for (int i = 0; i < scores.length; i++) {

				scores[i] = inputHelper.inputThrowScore(player.getName(), i + 1);
			}

			player.addRoundScore(scores);
		}
	}

	public void showAllGames() {

		List<GameResult> results = repository.findAll();

		scoreBoard.printGameResults(results);
	}

	public void findGameById() {

		long gameId = inputHelper.inputGameId();

		GameResult result = repository.findByGameId(gameId);

		if (result == null) {

			consoleView.printGameNotFound();
			return;
		}

		scoreBoard.printGameResult(result);
	}

	public void findGamesByDate() {

		LocalDate date = inputHelper.inputDate();

		List<GameResult> results = repository.findByDate(date);

		scoreBoard.printGameResults(results);
	}

	public void showLatestGames() {

		List<GameResult> results = repository.findLatest();

		scoreBoard.printGameResults(results);
	}
}