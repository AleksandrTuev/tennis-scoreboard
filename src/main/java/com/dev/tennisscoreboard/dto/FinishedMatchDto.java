package com.dev.tennisscoreboard.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class FinishedMatchDto {
    private PlayerDto playerOne;
    private PlayerDto playerTwo;
    private PlayerDto winner;
}
