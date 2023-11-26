-- insert this dummy data into the data bank
-- Natsu will always  be have top high score
insert into INT_leaderboard (player_name, score) values ('Natsu',200);
insert into INT_leaderboard (player_name, score) values
     ('Naruto Uzumaki',     floor(random() * 200) + 1),
     ('Son Goku',           floor(random() * 200) + 1),
     ('Monkey D. Luffy',    floor(random() * 200) + 1),
     ('Edward Elric',       floor(random() * 200) + 1),
     ('Saitama',            floor(random() * 200) + 1),
     ('Vegeta',             floor(random() * 200) + 1),
     ('Ichigo Kurosaki',    floor(random() * 200) + 1),
     ('Levi Ackerman',      floor(random() * 200) + 1),
     ('Eren Yeager',        floor(random() * 200) + 1),
     ('Spike Spiegel',      floor(random() * 200) + 1);

-- select high scores
select player_name, score , score_time from INT_leaderboard
order by score desc;

-- select the first 5 high scores;
select player_name, score, score_time from INT_leaderboard
order by score desc
fetch first 5 rows  with ties;

-- select then whole table
select * from INT_leaderboard;

