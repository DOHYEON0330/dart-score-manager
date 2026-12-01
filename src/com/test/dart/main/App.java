package com.test.dart.main;

import java.util.Scanner;

import com.test.dart.repository.GameFileRepository;
import com.test.dart.service.DartGameService;
import com.test.dart.service.ScoreService;
import com.test.dart.ui.ConsoleView;
import com.test.dart.ui.ScoreBoard;
import com.test.dart.util.InputHelper;

public class App {

	private InputHelper inputHelper;
	private ConsoleView consoleView;
	private DartGameService gameService;

	public App() {

		Scanner scanner = new Scanner(System.in);

		this.inputHelper = new InputHelper(scanner);

		this.consoleView = new ConsoleView();

		GameFileRepository repository = new GameFileRepository();

		ScoreService scoreService = new ScoreService();

		ScoreBoard scoreBoard = new ScoreBoard(scoreService);

		this.gameService = new DartGameService(inputHelper, repository, scoreService, consoleView, scoreBoard);
	}

	public static void main(String[] args) {

		App app = new App();

		app.run();
	}

	public void run() {

		boolean running = true;

		while (running) {

			consoleView.showMainMenu();

			int menu = inputHelper.inputMainMenu();

			switch (menu) {

			case 1:
				gameService.startGame();
				break;

			case 2:
				runRecordMenu();
				break;

			case 3:
				running = false;
				break;
			}
		}

		inputHelper.close();
		consoleView.printExitMessage();
	}

	private void runRecordMenu() {

		boolean running = true;

		while (running) {

			consoleView.showRecordMenu();

			int menu = inputHelper.inputRecordMenu();

			switch (menu) {

			case 1:
				gameService.showAllGames();
				break;

			case 2:
				gameService.findGameById();
				break;

			case 3:
				gameService.findGamesByDate();
				break;

			case 4:
				gameService.showLatestGames();
				break;

			case 0:
				running = false;
				break;
			}
		}
	}
}