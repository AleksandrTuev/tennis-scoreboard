CREATE TABLE IF NOT EXISTS players
(
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR NOT NULL UNIQUE
);

-- CREATE TABLE IF NOT EXISTS matches
-- (
--     id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
--     player1 INTEGER REFERENCES players(id),
--     player2 INTEGER REFERENCES players(id),
--     winner INTEGER REFERENCES players(id),
--
--     UNIQUE (player1, player2)
-- );



