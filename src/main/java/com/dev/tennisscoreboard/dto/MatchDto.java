package com.dev.tennisscoreboard.dto;

import lombok.*;

import java.util.UUID;

//@Getter
//@Setter
//@NoArgsConstructor //либо вместо @Setter и @NoArgumentsConstructor использовать @Builder
@Data // Дает геттеры, сеттеры и пустой конструктор
@NoArgsConstructor
@AllArgsConstructor
//Для DTO объектов вместо @Setter и @Getter лучше использовать @Data так там есть и @Setter, @Getter, @ToString и @HashCode
public class MatchDto {
    private UUID uuid;
    private PlayerDto playerOne;
    private PlayerDto playerTwo;

    private int player1Points;
    private int player1Games;
    private int player1Sets;

    private int player2Points;
    private int player2Games;
    private int player2Sets;
}
