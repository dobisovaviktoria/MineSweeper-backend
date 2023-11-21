
DROP USER IF EXISTS postgres;
CREATE USER postgres WITH PASSWORD  'Student_1234';
GRANT ALL PRIVILEGES ON DATABASE ascii01 TO postgres;

CREATE TABLE INT_leaderboard(
    primary key(name),
    name varchar(255) NOT NULL ,
    score int not null ,
    scoreTime timestamp not null ,

);