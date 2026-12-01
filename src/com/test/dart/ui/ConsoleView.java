package com.test.dart.ui;

public class ConsoleView {

	public void showMainMenu() {

		System.out.println();
		System.out.println("==============================");
		System.out.println("       다트 스코어 프로그램");
		System.out.println("==============================");
		System.out.println("1. 경기 시작");
		System.out.println("2. 경기 기록 조회");
		System.out.println("3. 프로그램 종료");
		System.out.println("------------------------------");
	}

	public void showRecordMenu() {

		System.out.println();
		System.out.println("===== 경기 기록 조회 =====");
		System.out.println("1. 전체 경기 기록 조회");
		System.out.println("2. 게임 ID로 조회");
		System.out.println("3. 날짜별 조회");
		System.out.println("4. 최신순 조회");
		System.out.println("0. 이전 메뉴");
	}

	public void printNewGameTitle() {

		System.out.println();
		System.out.println("===== 새 경기 시작 =====");
	}

	public void printGameStart(long gameId) {

		System.out.println();
		System.out.printf("게임 ID %d번 경기를 시작합니다.%n", gameId);
	}

	public void printRoundStart(int roundNumber) {

		System.out.println();
		System.out.printf("===== %d라운드 시작 =====%n", roundNumber);
	}

	// 반드시 ConsoleView 클래스 내부에 작성
	public void printPlayerScoreInputTitle(int playerNo, String playerName) {

		System.out.println();
		System.out.println("------------------------------");

		System.out.printf("%d번 %s 선수 점수 입력%n", playerNo, playerName);

		System.out.println("------------------------------");
	}

	public void printSaveSuccess(String path) {

		System.out.println();
		System.out.println("경기 결과가 저장되었습니다.");
		System.out.println("저장 경로: " + path);
	}

	public void printSaveFailure() {

		System.out.println("경기 결과 저장에 실패했습니다.");
	}

	public void printGameNotFound() {

		System.out.println("해당 게임 ID의 경기 기록이 없습니다.");
	}

	public void printNoRecords() {

		System.out.println("조회된 경기 기록이 없습니다.");
	}

	public void printExitMessage() {

		System.out.println();
		System.out.println("다트 스코어 프로그램을 종료합니다.");
	}
}