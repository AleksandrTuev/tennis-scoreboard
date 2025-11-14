CREATE TABLE players
(
    --не стоит автоинкремент
    id INTEGER PRIMARY KEY,
    name VARCHAR NOT NULL UNIQUE
);

CREATE TABLE matches
(
    --не стоит автоинкремент
    id INTEGER PRIMARY KEY,
    player1 INTEGER REFERENCES players(id),
    player2 INTEGER REFERENCES players(id),
    winner INTEGER REFERENCES players(id),

    UNIQUE (player1, player2)
);

--если будет установлен автоинкремент, то поле id нужно будет убрать
INSERT INTO players(id, name) VALUES
                                  (1, 'Alex'),
                                  (2, 'Bobby');

--если будет установлен автоинкремент, то поле id нужно будет убрать
INSERT INTO matches(id, player1, player2, winner) VALUES (1, 1,2,1)



