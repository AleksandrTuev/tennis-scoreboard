package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.NewMatchDao;
import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.model.Player;

import java.util.UUID;

public class NewMatchService {
    private static final NewMatchService INSTANCE = new NewMatchService();

    private NewMatchService() {}

    public static NewMatchService getInstance() {
        return INSTANCE;
    }

    public String createNewMatch(final String namePlayer1,final String namePlayer2) {
        try {
            if (isPlayerExists(namePlayer1)) {
                throw new IllegalArgumentException("Player " + namePlayer1 + " exist");
            }
            if (isPlayerExists(namePlayer2)) {
                throw new IllegalArgumentException("Player " + namePlayer2 + " exist");
            }

            UUID uuid = UUID.randomUUID();
            Player player1 = createPlayer(namePlayer1);
            Player player2 = createPlayer(namePlayer2);
            Match match = new Match(uuid, player1.id(), player2.id());
            OngoingMatchesService.getInstance().saveMatch(match);
            return uuid.toString();

        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isPlayerExists(String namePlayer) {
        return NewMatchDao.getInstance().findByName(namePlayer).isPresent();
    }

    public Player createPlayer(String namePlayer) {
        //todo возвращается объект, но при создании матча используется только id
        int id = NewMatchDao.getInstance().savePlayer(namePlayer);
        return new Player(id, namePlayer);
    }
}
