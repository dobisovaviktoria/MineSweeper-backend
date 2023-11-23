create table INT_leaderboard (
                                 id SERIAL primary key,
                                 player_name varchar(255) not null,
                                 score numeric  not null,
                                 score_time timestamp default current_timestamp not null,
                                 minesweeper_board_dimension varchar(20)
);