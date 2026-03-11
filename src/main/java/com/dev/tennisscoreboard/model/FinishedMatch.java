package com.dev.tennisscoreboard.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name = "matches")
public class FinishedMatch {
    @Id
    private UUID id;

    @ManyToOne
//    @JoinColumn (name = "player1", referencedColumnName = "id")
    @JoinColumn (name = "player1")
    private Player playerOne;

    @ManyToOne
    @JoinColumn (name = "player2")
    private Player playerTwo;

    @ManyToOne
    @JoinColumn (name = "winner")
    private Player winner;
}
