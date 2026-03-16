package com.dev.tennisscoreboard.dto;

import lombok.*;

@Data
@NoArgsConstructor
public class FinishedMatchDto {
    private PlayerDto playerOne;
    private PlayerDto playerTwo;
    private PlayerDto winner;
}
