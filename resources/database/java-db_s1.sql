DROP DATABASE IF EXISTS ascii01;

CREATE DATABASE ascii01;

DROP TABLE IF EXISTS INT_leaderboard;
CREATE USER postgres WITH PASSWORD  'Student_1234';
DROP USER IF EXISTS postgres;
GRANT ALL PRIVILEGES ON DATABASE ascii01 TO postgres;

CREATE TABLE INT_leaderboard(
    primary key(name),
    name varchar(255) NOT NULL ,
    score int not null ,
    scoreTime timestamp not null ,

);