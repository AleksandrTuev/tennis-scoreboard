-- DROP TABLE IF EXISTS matches;
-- DROP TABLE IF EXISTS players;

CREATE TABLE IF NOT EXISTS players
(
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS matches
(
    id UUID NOT NULL UNIQUE,
    player1 INTEGER REFERENCES players(id),
    player2 INTEGER REFERENCES players(id),
    winner INTEGER REFERENCES players(id)
);

-- INSERT INTO players(name)
-- VALUES ('Alex'),
--        ('Bobby'),
--        ('Karl'),
--        ('Lola'),
--        ('Zhenya'),
--        ('Max'),
--        ('Vasya'),
--        ('Mary');
--
-- INSERT INTO matches(id, player1, player2, winner)
-- VALUES ( 'f47ac10b-58cc-4372-a567-0e02b2c3d479', 1, 2,1 ),
--        ('5d6b8a21-9e8c-4a31-b65f-4d2c8e9f1a0b', 3, 4, 4),
--        ('8c7d6e5f-4a3b-2c1d-0e9f-8a7b6c5d4e3f', 5, 6, 5),
--        ('1a2b3c4d-5e6f-7a8b-9c0d-1e2f3a4b5c6d', 7, 8, 7),
--        ('f9e8d7c6-b5a4-3210-9876-543210fedcba', 1 ,5, 5),
--        ('00000000-1234-4000-8000-000000000000', 1,6, 1),
--        ('a1b2c3d4-e5f6-4a7b-8c9d-0e1f2a3b4c5d', 1, 4,4),
--        ('9f8e7d6c-5b4a-3f2e-1d0c-9b8a7f6e5d4c', 1, 8,8),
--        ('d290f1ee-6c54-4b01-90e6-d701748f0851', 3, 1, 1),
--        ('71b2c3d4-e567-4890-a123-f4567890abcd', 5, 1, 5);





