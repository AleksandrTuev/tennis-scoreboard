package com.dev.tennisscoreboard.model;

import com.dev.tennisscoreboard.score.Score;
import lombok.*;

import java.util.UUID;

@Setter
@Getter
@ToString
//@NoArgsConstructor(force = true) - не работало с final полями
public class Match {
    private final UUID uuid;
    private final Player playerOne;
    private final Player playerTwo;

    private final Score score;

    public Match(UUID uuid, Player playerOne, Player playerTwo) {
        this.uuid = uuid;
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.score = new Score();
    }
}
