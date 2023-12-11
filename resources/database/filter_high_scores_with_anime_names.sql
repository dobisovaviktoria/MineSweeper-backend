-- insert this dummy data into the data bank
drop table if exists int_leaderboard;
-- create table
CREATE TABLE INT_leaderboard
(
    id                          SERIAL primary key,
    player_name                 varchar(255)                        not null,
    score                       numeric                             not null,
    score_time                  timestamp default current_timestamp not null,
    minesweeper_board_dimension varchar(20)
);

-- Natsu will always have the top high score
-- Return inserted or modified rows
--  Source: https://www.postgresql.org/docs/current/dml-returning.html
insert into INT_leaderboard (player_name, score)
values ('Natsu', 200) returning id;

insert into INT_leaderboard (player_name, score)
values ('Natsu', 200) returning *;

-- Dummy data
INSERT INTO INT_leaderboard (player_name, score)
VALUES ('Naruto Uzumaki', floor(random() * 200) + 1),
       ('Naruto Uzumaki', floor(random() * 200) + 1),
       ('Naruto Uzumaki', floor(random() * 200) + 1),
       ('Naruto Uzumaki', floor(random() * 200) + 1),
       ('Naruto Uzumaki', floor(random() * 200) + 1),
       ('Son Goku', floor(random() * 200) + 1),
       ('Son Goku', floor(random() * 200) + 1),
       ('Son Goku', floor(random() * 200) + 1),
       ('Son Goku', floor(random() * 200) + 1),
       ('Son Goku', floor(random() * 200) + 1),
       ('Monkey D. Luffy', floor(random() * 200) + 1),
       ('Monkey D. Luffy', floor(random() * 200) + 1),
       ('Monkey D. Luffy', floor(random() * 200) + 1),
       ('Monkey D. Luffy', floor(random() * 200) + 1),
       ('Monkey D. Luffy', floor(random() * 200) + 1),
       ('Edward Elric', floor(random() * 200) + 1),
       ('Edward Elric', floor(random() * 200) + 1),
       ('Edward Elric', floor(random() * 200) + 1),
       ('Edward Elric', floor(random() * 200) + 1),
       ('Edward Elric', floor(random() * 200) + 1),
       ('Natsu', floor(random() * 200) + 1),
       ('Natsu', floor(random() * 200) + 1),
       ('Natsu', floor(random() * 200) + 1),
       ('Natsu', floor(random() * 200) + 1),
       ('Vegeta', floor(random() * 200) + 1),
       ('Vegeta', floor(random() * 200) + 1),
       ('Vegeta', floor(random() * 200) + 1),
       ('Vegeta', floor(random() * 200) + 1),
       ('Vegeta', floor(random() * 200) + 1),
       ('Ichigo Kurosaki', floor(random() * 200) + 1),
       ('Ichigo Kurosaki', floor(random() * 200) + 1),
       ('Ichigo Kurosaki', floor(random() * 200) + 1),
       ('Ichigo Kurosaki', floor(random() * 200) + 1),
       ('Ichigo Kurosaki', floor(random() * 200) + 1),
       ('Levi Ackerman', floor(random() * 200) + 1),
       ('Levi Ackerman', floor(random() * 200) + 1),
       ('Levi Ackerman', floor(random() * 200) + 1),
       ('Levi Ackerman', floor(random() * 200) + 1),
       ('Levi Ackerman', floor(random() * 200) + 1),
       ('Eren Yeager', floor(random() * 200) + 1),
       ('Eren Yeager', floor(random() * 200) + 1),
       ('Eren Yeager', floor(random() * 200) + 1),
       ('Eren Yeager', floor(random() * 200) + 1),
       ('Eren Yeager', floor(random() * 200) + 1),
       ('Spike Spiegel', floor(random() * 200) + 1),
       ('Spike Spiegel', floor(random() * 200) + 1),
       ('Spike Spiegel', floor(random() * 200) + 1),
       ('Spike Spiegel', floor(random() * 200) + 1),
       ('Spike Spiegel', floor(random() * 200) + 1);

-- select high scores
select player_name, score, score_time
from INT_leaderboard
order by score desc;

-- select the first 5 high scores;
select player_name, score, score_time
from INT_leaderboard
where player_name = 'Natsu'
order by score desc, score_time desc
    fetch first 5 rows
with ties;

-- select then whole table
select *
from INT_leaderboard;

-- select player_name, score, score_time,
-- rank() over( order by  player_name , score desc
--     fetch first 5 rows with ties
--     )from INT_leaderboard;
--


select player_name,
       score,
       score_time,
       rank() over (order by player_name, score desc)
from int_leaderboard;


-- show the top scores
select top_players.*
from (SELECT int_leaderboard.id,
             int_leaderboard.player_name,
             int_leaderboard.score,
             to_char(int_leaderboard.score_time, 'yyyy/mm/dd HH:MI:SS') as score_time,
             int_leaderboard.minesweeper_board_dimension,
             rank()                                                        OVER (PARTITION BY player_name ORDER BY score DESC)
      FROM int_leaderboard) top_players
where rank <= 5;

select top_players.*
from (SELECT int_leaderboard.*,
             rank() OVER (PARTITION BY player_name ORDER BY score DESC)
      FROM int_leaderboard) top_players
where rank <= 5;

select player_name, score, score_time
from int_leaderboard;