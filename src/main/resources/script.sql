DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS users
(
    username VARCHAR(128) PRIMARY KEY ,
    firstname VARCHAR(128),
    lastname VARCHAR(128),
    birth_date DATE,
    age INT,
    role VARCHAR(32)
);