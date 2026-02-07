package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.dao.NewMatchDao;
import com.dev.tennisscoreboard.dto.PlayerDto;
import com.dev.tennisscoreboard.mapper.Mappable;
import com.dev.tennisscoreboard.mapper.PlayerMapper;
import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.model.Player;

import java.util.Optional;
import java.util.UUID;

public class NewMatchService {
    private static final NewMatchService INSTANCE = new NewMatchService();

    private NewMatchService() {
    }

    public static NewMatchService getInstance() {
        return INSTANCE;
    }

    public String createNewMatch(final String namePlayer1, final String namePlayer2) {
        try {
            UUID uuid = UUID.randomUUID();

            Player playerOne = getPlayer(namePlayer1);
            Player playerTwo = getPlayer(namePlayer2);

            Match match = new Match(uuid, playerOne, playerTwo);
            OngoingMatchesService.getInstance().saveMatch(match);

            return uuid.toString();

        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
    }

    public Player getPlayer(String name) {
        Optional<Player> player = NewMatchDao.getInstance().findByName(name);
        return player.orElseGet(() -> createPlayer(name));
    }

    private Player createPlayer(String namePlayer) {
        int id = NewMatchDao.getInstance().savePlayer(namePlayer);
        return new Player(id, namePlayer);
    }
}
