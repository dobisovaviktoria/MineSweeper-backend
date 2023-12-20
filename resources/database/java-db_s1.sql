DROP DATABASE IF EXISTS ascii01;

CREATE DATABASE ascii01;

-- DROP TABLE IF EXISTS INT_leaderboard;
--
-- CREATE TABLE INT_leaderboard (
--     id SERIAL primary key,
--     player_name varchar(255) not null,
--     score numeric  not null,
--     score_time timestamp default current_timestamp not null,
--     minesweeper_board_dimension varchar(20)
-- );

CREATE TABLE IF NOT EXISTS int_player
(
    id         serial PRIMARY KEY,
    first_name varchar(100) NOT NULL,
    last_name  varchar(100) NOT NULL,
    created_at timestamp default current_timestamp,
    UNIQUE (first_name, last_name)
);

CREATE TABLE IF NOT EXISTS int_board
(
    id                  serial PRIMARY KEY,
    player_id           int
        CONSTRAINT fk_player_id REFERENCES int_player (id),
    row_count           int NOT NULL,
    column_count        int NOT NULL,
    score               int        default 0,
    revealed_cell_count int        default 0,
    level               varchar(1) default '1'
        CONSTRAINT ck_level check (level in ('1', '2', '3')),
    can_play            boolean    default false,
    created_at          timestamp  default current_timestamp
);

CREATE TABLE IF NOT EXISTS int_game_duration
(
    id       serial PRIMARY KEY,
    board_id int
        CONSTRAINT fk_board_id REFERENCES int_board (id),
    duration numeric NOT NULL
);

CREATE TABLE IF NOT EXISTS int_square
(
    id            serial PRIMARY KEY,
    board_id      int
        CONSTRAINT fk_board_id REFERENCES int_board (id),
    row_number    int NOT NULL,
    column_number int NOT NULL,
    is_revealed   boolean default false,
    is_mine       boolean default false,
    is_flagged    boolean default false,
    neighbours    int     default 0
);