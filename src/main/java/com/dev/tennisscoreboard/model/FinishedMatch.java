package com.dev.tennisscoreboard.model;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class FinishedMatch {
    private UUID id;
    private Player PlayerOne;
    private Player PlayerTwo;
    private Player Winner;

}
