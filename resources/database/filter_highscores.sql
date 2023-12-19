-- Sprint 2
insert into int_player (first_name, last_name)
values ('Player 1', 'Player 1'),
       ('Player 2', 'Player 1'),
       ('Player 3', 'Player 1'),
       ('Player 4', 'Player 1'),
       ('Player 5', 'Player 1'),
       ('Player 6', 'Player 1'),
       ('Player 7', 'Player 1')
returning *;

insert into int_board (player_id, row_count, column_count, score, level)
VALUES (1, 9, 9, 50, 1),
       (2, 9, 9, 60, 1),
       (3, 9, 9, 70, 1),
       (4, 9, 9, 80, 1),
       (5, 9, 9, 90, 1),
       (6, 9, 9, 100, 1)
returning *;

insert into int_game_duration (board_id, duration)
values (1, 5),
       (1, 6),
       (2, 7),
       (2, 8),
       (3, 9),
       (3, 10),
       (3, 11)
returning *;

insert into int_square (board_id, row_number, column_number, cell_content)
VALUES (1, 1, 1, 'M'),
       (1, 2, 2, 'M'),
       (1, 3, 3, 'M'),
       (1, 4, 4, 'M'),
       (1, 5, 5, 'M'),
       (1, 6, 6, 'M'),
       (1, 7, 7, 'M'),
       (1, 8, 8, 'M'),
       (1, 9, 9, 'M'),
       (1, 10, 10, 'M'),
       (1, 11, 11, 'M'),
       (1, 12, 12, 'M'),
       (1, 13, 13, 'M')
returning *;

-- Get top 5 Players
select ip.id                                         as player_id,
       initcap(ip.first_name)                        as first_name,
       initcap(ip.last_name)                         as last_name,
       ib.row_count,
       ib.column_count,
       ib.score,
       ib.level,
       gd.board_id,
       sum(gd.duration)                              as game_duration,
       to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') as board_created_at
from int_player ip
         join int_board ib on ip.id = ib.player_id
         join int_game_duration gd on ib.id = gd.board_id
group by ip.id, initcap(ip.first_name), initcap(ip.last_name),
         ib.row_count, ib.column_count, ib.score, ib.level, gd.board_id,
         to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS')
order by ib.score desc, board_created_at desc
    FETCH FIRST 5 ROWS
WITH TIES;

-- Search by Player name
select ip.id,
       initcap(ip.first_name)                        as first_name,
       initcap(ip.last_name)                         as last_name,
       ib.player_id,
       ib.row_count,
       ib.column_count,
       ib.score,
       ib.level,
       gd.board_id,
       gd.duration,
       to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') as board_created_at
from int_player ip
         join int_board ib on ip.id = ib.player_id
         join int_game_duration gd on ib.id = gd.board_id
where lower(concat(first_name, ' ', last_name)) like lower('intplayer 3%')
order by ib.score desc, ib.created_at desc;


-- Get Player session
select ip.id,
       initcap(ip.first_name)                        as first_name,
       initcap(ip.last_name)                         as last_name,
       ib.player_id,
       ib.row_count,
       ib.column_count,
       ib.score,
       to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') as board_created_at,
       i.row_number,
       i.column_number,
       i.cell_content
from int_player ip
         join int_board ib on ip.id = ib.player_id
         join int_square i on ib.id = i.board_id
where ip.id = 1
order by ib.score desc, ib.created_at desc;

--retrieve board
select id,
       player_id,
       row_count,
       column_count,
       score,
       level,
       created_at
from int_board
where player_id = 1
order by created_at desc
limit 1;

--retrieve squares
select board_id,
       id as square_id,
       row_number,
       column_number,
       cell_content,
       is_revealed,
       is_flagged
from int_square
where board_id = 1;

-- get all players
select *
from int_player
order by id;

-- delete squares
delete
from int_square
where board_id = 11;


----------------------------------------------------------
-- Sprint 1
-- INSERT INTO INT_leaderboard (player_name, score, score_time)
-- VALUES ('Stom', 7, '2023-08-25 11:56:24'),
--        ('Lionel', 3, '2022-02-16 03:35:12'),
--        ('Andrea', 9, '2021-05-08 06:26:34'),
--        ('Edinson', 2, '2023-03-18 12:45:16'),
--        ('Iker', 8, '2022-06-04 16:54:18'),
--        ('Robin', 6, '2023-05-29 20:34:01'),
--        ('Mario', 1, '2022-10-04 16:54:18'),
--        ('Luis', 5, '2023-04-25 16:34:10'),
--        ('Juan', 4, '2022-11-18 14:36:59'),
--        ('Gareth', 10, '2023-07-30 12:45:50'),
--        ('Alice', 3, '2022-02-19 13:50:24'),
--        ('Yaya', 7, '2023-12-29 20:44:32');
--
-- SELECT player_name, score, score_time, coalesce(minesweeper_board_dimension,'') as board_dimension
-- FROM int_leaderboard
-- group by player_name, score, score_time,minesweeper_board_dimension
-- ORDER BY score DESC, score_time DESC
--     FETCH FIRST 5 ROWS
-- WITH TIES;

