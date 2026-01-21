package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.NewMatchDao;
import com.dev.tennisscoreboard.model.Player;

public class NewMatchService {
    private static final NewMatchService INSTANCE = new NewMatchService();

    private NewMatchService() {}

    public static NewMatchService getInstance() {
        return INSTANCE;
    }

    public void createNewMatch(String namePlayer1, String namePlayer2) {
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
        //todo
        return false;
    }

    public Player createPlayer(final String namePlayer) {
        int id = NewMatchDao.getInstance().createPlayer(namePlayer);
        return new Player(id, namePlayer);
    }
}
