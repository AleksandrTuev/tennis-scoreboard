package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.NewMatchDao;
import com.dev.tennisscoreboard.model.Player;

public class NewMatchService {
    private static final NewMatchService INSTANCE = new NewMatchService();

    private NewMatchService() {}

    public static NewMatchService getInstance() {
        return INSTANCE;
    }

    public void createNewMatch(final String namePlayer1,final String namePlayer2) {
        try {
            if (isPlayerExists(namePlayer1)) {
                throw new IllegalArgumentException("Player " + namePlayer1 + " exist");
            }
            if (isPlayerExists(namePlayer2)) {
                throw new IllegalArgumentException("Player " + namePlayer2 + " exist");
            }

            System.out.println(createPlayer(namePlayer1));
            System.out.println(createPlayer(namePlayer2));
            int q = 123;


            //todo
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isPlayerExists(String namePlayer) {
        return NewMatchDao.getInstance().findByName(namePlayer).isPresent();
    }

    public Player createPlayer(String namePlayer) {
        int id = NewMatchDao.getInstance().savePlayer(namePlayer);
        return new Player(id, namePlayer);
    }
}
