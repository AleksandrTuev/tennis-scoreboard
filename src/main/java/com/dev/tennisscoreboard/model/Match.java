package com.dev.tennisscoreboard.model;

import com.dev.tennisscoreboard.score.Score;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Match {
    UUID uuid;
    Player playerOne;
    Player playerTwo;
    Score score;
}
