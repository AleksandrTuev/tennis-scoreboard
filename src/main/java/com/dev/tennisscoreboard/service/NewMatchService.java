package com.dev.tennisscoreboard.service;

import com.dev.tennisscoreboard.repository.PlayerRepository;
import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.score.Score;

import java.util.Optional;
import java.util.UUID;

public class NewMatchService {
    private static final NewMatchService INSTANCE = new NewMatchService();
    private static final OngoingMatchesService ongoingMatchesService = OngoingMatchesService.getInstance();
    private final PlayerRepository playerRepository = PlayerRepository.getInstance();

    private NewMatchService() {
    }

    public static NewMatchService getInstance() {
        return INSTANCE;
    }

    public String createNewMatch(final String namePlayer1, final String namePlayer2) {
        UUID uuid = UUID.randomUUID();

        Player playerOne = getPlayer(namePlayer1);
        Player playerTwo = getPlayer(namePlayer2);

        Match match = new Match(uuid, playerOne, playerTwo,new Score());
        ongoingMatchesService.saveMatch(match);

        return uuid.toString();
    }

    public Player getPlayer(String name) {
        Optional<Player> player = playerRepository.findByName(name);
        return player.orElseGet(() -> createPlayer(name));
    }

    private Player createPlayer(String name) {
        int id = playerRepository.save(name);
        return new Player(id, name);
    }
}
