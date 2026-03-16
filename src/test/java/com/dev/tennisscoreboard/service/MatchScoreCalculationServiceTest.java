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

    @BeforeEach
    void setUp() {
        playerOne = new Player(1, "Ivan");
        Player playerTwo = new Player(2, "Vlad");
        match = new Match(UUID.randomUUID(), playerOne, playerTwo, new Score());
    }

    @Test
    void shouldIncrementPointsFromZeroToFifteen() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true, 1);
        assertEquals(Point.FIFTEEN, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldIncrementPointsFromFortyToAdvantage () {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,4);
        assertEquals(Point.ADVANTAGE, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldWinGameWhenPointWonAtFortyAndOpponentHasLess() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,5);
        assertEquals(Point.ZERO, match.getScore().getPlayerOnePoints());
        assertEquals(1, match.getScore().getPlayerOneGames());
    }

    @Test
    void shouldSetAdvantageWhenPlayerWinsPointAtDeuce() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,3);
        addPoints(false, 3);
        addPoints(true,1);
        assertEquals(Point.ADVANTAGE, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldReturnToDeuceWhenAdvantagePlayerLosesPoint() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,3);
        assertEquals(Point.FORTY, match.getScore().getPlayerOnePoints());
        addPoints(false, 4);
        assertEquals(Point.ADVANTAGE, match.getScore().getPlayerTwoPoints());
        addPoints(true,1);
        assertEquals(Point.FORTY, match.getScore().getPlayerOnePoints());
        assertEquals(Point.FORTY, match.getScore().getPlayerTwoPoints());
    }

    @Test
    void shouldWinGameAfterAdvantageStatus() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,3);
        assertEquals(Point.FORTY, match.getScore().getPlayerOnePoints());
        addPoints(false, 1);
        addPoints(true,2);
        assertEquals(1, match.getScore().getPlayerOneGames());
    }

    @Test
    void shouldWinSetWhenScoreIs_6_0() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,31);
        assertEquals(1, match.getScore().getPlayerOneSets());
        assertEquals(0, match.getScore().getPlayerTwoSets());
    }

    @Test
    void shouldContinueSetWhenScoreIs_5_5() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,15);
        addPoints(false, 15);
        addPoints(true,1);
        assertEquals(0, match.getScore().getPlayerOneSets());
        assertEquals(0, match.getScore().getPlayerOneTieBreakPoints());
        assertEquals(Point.FIFTEEN, match.getScore().getPlayerOnePoints());
    }

    @Test
    void shouldStartTieBreakWhenScoreIs_6_6() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,30);
        addPoints(false,30);
        addPoints(true,1);
        assertEquals(1, match.getScore().getPlayerOneTieBreakPoints());
    }

    @Test
    void shouldWinTieBreakOnlyWithTwoPointsDifference() {
        matchScoreCalculationService.initializeVariables(match, playerOne.getId());
        addPoints(true,30);
        addPoints(false,30);
        addPoints(true,9);
        addPoints(false,7);
        addPoints(true,1);
        assertEquals(1, match.getScore().getPlayerOneSets());
    }

    void addPoints(boolean isPlayerOneServes, int points) {
        if (isPlayerOneServes) {
            for (int i = 0; i < points; i++) {
                matchScoreCalculationService.increase();
            }
        } else {
            for (int i = 0; i < points; i++) {
                match.getScore().count(false);
            }
        }
    }
}