# 다트 게임 점수 관리 – Java 콘솔 프로젝트

> 쌍용교육센터 Java Full-Stack 과정 Java 프로젝트 (2026.08)
> **인원** 3인 팀 편성, 설계·구현 1인 · **기술** Java 21, 표준 라이브러리만 사용

## 프로젝트 소개

다트 게임의 점수를 라운드별로 입력하면 누적 점수와 순위를 바로 보여 주고, 끝난 게임은 파일에 저장해 다시 조회할 수 있는 콘솔 프로그램입니다.
외부 라이브러리 없이 객체 설계와 계층 분리, 파일 입출력을 직접 구현하는 데 집중했습니다.

## 주요 기능

- 게임 진행: 선수 2~10명, 라운드 1~100회, 라운드마다 선수별 3번 투척 점수(0~60) 입력
- 라운드가 끝날 때마다 라운드 점수, 누적 점수, 현재 순위 출력 (동점은 같은 순위)
- 게임 종료 시 최종 순위, 평균 점수, 최고 라운드, 우승자(공동 우승 포함) 출력
- 기록 조회: 전체 기록, 게임 번호로 조회, 날짜별 조회, 최근 게임 순 조회
- 잘못된 입력은 범위와 형식을 검사해 다시 입력받음

## 구조

```
src/com/test/dart/
├─ main/        App – 메뉴 흐름
├─ entity/      Player, DartGame, GameResult – 선수·게임·결과 데이터
├─ service/     DartGameService – 게임 진행과 기록 조회
│               ScoreService – 누적 점수, 순위, 우승자 계산
├─ repository/  GameFileRepository – 텍스트 파일 저장·조회
├─ ui/          ConsoleView, ScoreBoard – 메뉴와 점수판 출력
└─ util/        InputHelper – 입력 검증
data/dart_games.txt   저장 예시 (GAME / PLAYER / WINNER / END 형식)
```

화면 출력(ui), 점수 계산(service), 저장(repository)을 나눠, 점수 규칙이나 저장 방식을 바꿀 때 다른 계층은 고치지 않아도 되도록 했습니다.

## 실행 방법

Eclipse에서 프로젝트로 가져와 `App.java`를 실행하거나, 터미널에서 실행합니다.

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin com.test.dart.main.App
```

기록은 실행 위치의 `data/dart_games.txt`에 저장됩니다.
