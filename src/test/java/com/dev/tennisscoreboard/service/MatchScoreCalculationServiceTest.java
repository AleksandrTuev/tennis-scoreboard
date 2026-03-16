package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.score.Point;
import com.dev.tennisscoreboard.score.Score;
import org.junit.jupiter.api.*;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class MatchScoreCalculationServiceTest {
    private static final MatchScoreCalculationService matchScoreCalculationService = MatchScoreCalculationService
            .getInstance();
    private Match match;
    private Player playerOne;
    private Player playerTwo;
    private Score score;

    @BeforeEach
    void setUp() {
        playerOne = new Player(1, "Ivan");
        playerTwo = new Player(2, "Vlad");
        score = new Score();
        match = new Match(UUID.randomUUID(), playerOne, playerTwo, score);
    }

    @Test
    void shouldIncrementPointsFromZeroToFifteen() {
        //0 - 15
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(1);
        assertEquals(Point.FIFTEEN, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldIncrementPointsFromFortyToAdvantage () {
        //40 - AD
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(4);
        assertEquals(Point.ADVANTAGE, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldWinGameWhenPointWonAtFortyAndOpponentHasLess() {
        //p1 - 40 / p2 < 40
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(5);
        assertEquals(Point.ZERO, match.getScore().getPlayerOnePoints());
        assertEquals(1, match.getScore().getPlayerOneGames());
    }

    @Test
    void shouldSetAdvantageWhenPlayerWinsPointAtDeuce() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        match.getScore().setPlayerOnePoints(Point.FORTY);
        match.getScore().setPlayerTwoPoints(Point.FORTY);
        addPoints(1);
        assertEquals(Point.ADVANTAGE, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldReturnToDeuceWhenAdvantagePlayerLosesPoint() {
        //p1 - 40 / p2 - AD -> DEUCE
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(3);
        assertEquals(Point.FORTY, match.getScore().getPlayerOnePoints());
        match.getScore().setPlayerTwoPoints(Point.ADVANTAGE);
        assertEquals(Point.ADVANTAGE, match.getScore().getPlayerTwoPoints());
        addPoints(1);
        assertEquals(Point.FORTY, match.getScore().getPlayerOnePoints());
        assertEquals(Point.FORTY, match.getScore().getPlayerTwoPoints());
    }

    @Test
    void shouldWinGameAfterAdvantageStatus() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(3);
        assertEquals(Point.FORTY, match.getScore().getPlayerOnePoints());
        match.getScore().setPlayerTwoPoints(Point.FIFTEEN);
        addPoints(2);
        assertEquals(1, match.getScore().getPlayerOneGames());
    }

    @Test
    void shouldWinSetWhenScoreIs_6_0() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        match.getScore().setPlayerOneGames(6);
        addPoints(1);
        assertEquals(1, match.getScore().getPlayerOneSets());
        assertEquals(0, match.getScore().getPlayerTwoSets());
    }

    @Test
    void shouldContinueSetWhenScoreIs_5_5() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        match.getScore().setPlayerOneGames(5);
        match.getScore().setPlayerTwoGames(5);
        addPoints(1);
        assertEquals(0, match.getScore().getPlayerOneSets());
        assertEquals(0, match.getScore().getPlayerOneTieBreakPoints());
        assertEquals(Point.FIFTEEN, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldStartTieBreakWhenScoreIs_6_6() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        match.getScore().setPlayerOneGames(6);
        match.getScore().setPlayerTwoGames(6);
        addPoints(1);
        assertEquals(1, match.getScore().getPlayerOneTieBreakPoints());
    }

    @Test
    void shouldWinTieBreakOnlyWithTwoPointsDifference() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        match.getScore().setPlayerOneGames(6);
        match.getScore().setPlayerTwoGames(6);
        match.getScore().setPlayerOneTieBreakPoints(9);
        match.getScore().setPlayerTwoTieBreakPoints(7);
        addPoints(1);
        assertEquals(1, match.getScore().getPlayerOneSets());
    }

    void addPoints(int points) {
        for (int i = 0; i < points; i++) {
            matchScoreCalculationService.increase();
        }
    }
}