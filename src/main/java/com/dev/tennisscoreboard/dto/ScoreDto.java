package com.dev.tennisscoreboard.dto;

import com.dev.tennisscoreboard.score.Point;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ScoreDto {
    private Point playerOnePoints;
    private int playerOneGames;
    private int playerOneSets;

    private Point playerTwoPoints;
    private int playerTwoGames;
    private int playerTwoSets;

    private int playerOneTieBreakPoints;
    private int playerTwoTieBreakPoints;
}
