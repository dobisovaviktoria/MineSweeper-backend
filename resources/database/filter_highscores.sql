INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Stom', 7, '2023-08-25 11:56:24');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Lionel', 3, '2022-02-16 03:35:12');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Andrea', 9, '2021-05-08 06:26:34');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Edinson', 2, '2023-03-18 12:45:16');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Iker', 8, '2022-06-04 16:54:18');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Robin', 6, '2023-05-29 20:34:01');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Mario', 1, '2022-10-04 16:54:18');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Luis', 5, '2023-04-25 16:34:10');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Juan', 4, '2022-11-18 14:36:59');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Gareth', 10, '2023-07-30 12:45:50');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Lionel', 3, '2022-02-19 13:50:24');

INSERT INTO INT_leaderboard (player_name, score, score_time)
VALUES ('Yaya', 7, '2023-12-29 20:44:32');

SELECT player_name, score, score_time
FROM int_leaderboard
ORDER BY score DESC
FETCH FIRST 5 ROWS WITH TIES;
