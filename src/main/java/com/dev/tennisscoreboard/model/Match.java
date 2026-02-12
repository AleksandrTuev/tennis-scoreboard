package com.dev.tennisscoreboard.model;

import com.dev.tennisscoreboard.score.Score;
import lombok.*;

import java.util.UUID;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Match {
    UUID uuid;
    Player playerOne;
    Player playerTwo;
    Score score;
}
