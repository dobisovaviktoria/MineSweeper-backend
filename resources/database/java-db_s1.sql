DROP DATABASE IF EXISTS ascii01;

CREATE DATABASE ascii01;

DROP TABLE IF EXISTS INT_leaderboard;

CREATE TABLE INT_leaderboard (
    id SERIAL primary key,
    player_name varchar(255) not null,
    score numeric  not null,
    score_time timestamp default current_timestamp not null,
    minesweeper_board_dimension varchar(20)
);

-- INSERT INTO INT_leaderboard (player_name, score)
-- VALUES ('Natsu fairy tail', 100);
--
-- update  INT_leaderboard
-- set minesweeper_board_dimension = '9x9'
-- where minesweeper_board_dimension = 'Beginner';
--
select * from INT_leaderboard;

