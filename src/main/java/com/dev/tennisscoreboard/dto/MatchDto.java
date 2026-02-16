package com.dev.tennisscoreboard.dto;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchDto {
    private UUID uuid;
    private PlayerDto playerOne;
    private PlayerDto playerTwo;
    private ScoreDto score;
}
