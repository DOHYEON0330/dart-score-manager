package com.test.dart.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputHelper {

	private Scanner scanner;

	public InputHelper(Scanner scanner) {
		this.scanner = scanner;
	}

	public int inputMainMenu() {

		return inputInt("메뉴 선택: ", 1, 3);
	}

	public int inputRecordMenu() {

		return inputInt("메뉴 선택: ", 0, 4);
	}

	public int inputPlayerCount() {

		return inputInt("선수 수 입력(2~10명): ", 2, 10);
	}

	public String inputPlayerName(int playerNo) {

		while (true) {

			System.out.printf("%d번 선수 이름: ", playerNo);

			String name = scanner.nextLine().trim();

			if (name.isEmpty()) {

				System.out.println("선수 이름을 입력해주세요.");

				continue;
			}

			if (name.contains("|") || name.contains(",") || name.contains("/")) {

				System.out.println("선수 이름에는 |, 쉼표, / 문자를 사용할 수 없습니다.");

				continue;
			}

			if (name.length() > 20) {

				System.out.println("선수 이름은 20자 이하로 입력해주세요.");

				continue;
			}

			return name;
		}
	}

	public int inputRoundCount() {

		return inputInt("라운드 수 입력(1~100): ", 1, 100);
	}

	public int inputThrowScore(String playerName, int throwNumber) {

		return inputInt(String.format("%s 선수 %d차 투척 점수(0~60): ", playerName, throwNumber), 0, 60);
	}

	public long inputGameId() {

		while (true) {

			System.out.print("조회할 게임 ID: ");

			String input = scanner.nextLine().trim();

			try {

				long gameId = Long.parseLong(input);

				if (gameId < 1) {

					System.out.println("게임 ID는 1 이상이어야 합니다.");

					continue;
				}

				return gameId;

			} catch (Exception e) {

				System.out.println("게임 ID는 정수로 입력해주세요.");
			}
		}
	}

	public LocalDate inputDate() {

		while (true) {

			System.out.print("조회 날짜(yyyy-MM-dd): ");

			String input = scanner.nextLine().trim();

			try {

				return LocalDate.parse(input);

			} catch (DateTimeParseException e) {

				System.out.println("날짜를 yyyy-MM-dd 형식으로 입력해주세요.");
			}
		}
	}

	public int inputInt(String message, int min, int max) {

		while (true) {

			System.out.print(message);

			String input = scanner.nextLine().trim();

			try {

				int value = Integer.parseInt(input);

				if (value < min || value > max) {

					System.out.printf("%d 이상 %d 이하로 입력해주세요.%n", min, max);

					continue;
				}

				return value;

			} catch (Exception e) {

				System.out.println("정수를 입력해주세요.");
			}
		}
	}

	public void close() {
		scanner.close();
	}
}