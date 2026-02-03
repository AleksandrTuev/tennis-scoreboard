package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.model.Match;

import java.util.UUID;

public class MatchScoreCalculationService {
    private static final MatchScoreCalculationService INSTANCE = new MatchScoreCalculationService();

    private MatchScoreCalculationService() {}

    public static MatchScoreCalculationService getInstance() {
        return INSTANCE;
    }

    public void calculateMatchScore(UUID uuid, int playerId) {
        Match match = OngoingMatchesService.getInstance().getMatch(uuid);
        if (match != null) {
            addPoint(match, playerId);
        }
    }

    private void addPoint(Match match, int playerId) {
        if (match.getPlayer1().id() == playerId) {
            match.setPlayer1Points();
        } else if (match.getPlayer2().id() == playerId) {
            match.setPlayer2Points();
        }

        checkPointsScore(match, playerId);
        ///
        //проверка поинтов
        // a>=3 and a - b >= 2 then WIN a -> обнуление поинтов a and b
        // b>=3 and b - a >= 2 then WIN b -> обнуление поинтов a and b
        //
        // if WIN then play addGamePlayer()
        //
        //проверка геймов
        // a=6 and b<5 then WIN a
        // b=6 and a<5 then WIN b
        // a=7 and b=6 then WIN a (тайм брейк)
        // b=7 and a=6 then WIN b (тайм брейк)
        //
        //if WIN then play addSetPlayer()
        //
        //проверка сетов (игра до 3х сетов)
        // a = 2 then WIN a
        // b = 2 then WIN b
        //записывается победа игроку
    }

    private void checkPointsScore(Match match, int playerId) {
        int playerOnePoints = match.getPlayer1Points();
        int playerTwoPoints = match.getPlayer2Points();

        if (match.getPlayer1().id() == playerId) {
            if ((playerOnePoints >= 3) && (playerOnePoints - playerTwoPoints >= 2)) {
                match.setPlayer1Games();
                match.resetPoints();
            }
        } else if (match.getPlayer2().id() == playerId) {
            if ((playerTwoPoints >= 3) && (playerTwoPoints - playerOnePoints >= 2)) {
                match.setPlayer2Games();
                match.resetPoints();
            }
        }
        checkGamesScore(match, playerId);
    }

    private void checkSetsScore(Match match, int playerId) {
        int sets1 = match.getPlayer1Sets();
        int sets2 = match.getPlayer2Sets();

        if (match.getPlayer1().id() == playerId) {
            if (sets1 == 2) {
                saveFinishedMatch(match, playerId);
                deleteMatch(match);
            }
        } else if (match.getPlayer2().id() == playerId) {
            if (sets2 == 2) {
                saveFinishedMatch(match, playerId);
                deleteMatch(match);
            }
        }
        /*
        * -передаётся матч в БД
        * -удаляется из MAP
        * */
    }

    private void deleteMatch(Match match) {
        OngoingMatchesService.getInstance().deleteMatch(match.getId());
    }

    private void saveFinishedMatch(Match match, int playerId) {
        FinishedMatchesPersistenceService.getInstance().saveMatch(match, playerId);
    }

    private void checkGamesScore(Match match, int playerId) {
        int games1 = match.getPlayer1Games();
        int games2 = match.getPlayer2Games();

        if (match.getPlayer1().id() == playerId) {
            if ((games1 == 6) && (games2 < 5)) {
                match.setPlayer1Sets();
                addScore(match);
                match.resetGames();
            } else if ((games1 == 7) && (games2 <= 6)) { //тай брейк
                match.setPlayer1Sets();
                addScore(match);
                match.resetGames();
            }
        } else if (match.getPlayer2().id() == playerId) {
            if ((games2 == 6) && (games1 < 5)) {
                match.setPlayer2Sets();
                addScore(match);
                match.resetGames();
            }  else if ((games2 == 7) && (games1 <= 6)) { //тай брейк
                match.setPlayer2Sets();
                addScore(match);
                match.resetGames();
            }
        }
        checkSetsScore(match, playerId);
    }

    private void addScore(Match match) {
        OngoingMatchesService.getInstance().setScore(match.getPlayer1Games(), match.getPlayer2Games());
    }
}
