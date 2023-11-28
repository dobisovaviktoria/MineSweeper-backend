INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Stom', 7, '2023-08-25 11:56:24'),
       ('Lionel', 3, '2022-02-16 03:35:12'),
       ('Andrea', 9, '2021-05-08 06:26:34'),
       ('Edinson', 2, '2023-03-18 12:45:16'),
       ('Iker', 8, '2022-06-04 16:54:18'),
       ('Robin', 6, '2023-05-29 20:34:01'),
       ('Mario', 1, '2022-10-04 16:54:18'),
       ('Luis', 5, '2023-04-25 16:34:10'),
       ('Juan', 4, '2022-11-18 14:36:59'),
       ('Gareth', 10, '2023-07-30 12:45:50'),
       ('Alice', 3, '2022-02-19 13:50:24'),
       ('Yaya', 7, '2023-12-29 20:44:32');

SELECT player_name, score, score_time, coalesce(minesweeper_board_dimension,'') as board_dimension
FROM int_leaderboard
group by player_name, score, score_time,minesweeper_board_dimension
ORDER BY score DESC, score_time DESC
    FETCH FIRST 5 ROWS
WITH TIES;

