DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS users
(
    id BIGINT PRIMARY KEY,
    username VARCHAR(128) UNIQUE,
    firstname VARCHAR(128),
    lastname VARCHAR(128),
    birth_date DATE,
    role VARCHAR(32),
    info JSONB
);

CREATE SEQUENCE users_id_seq
OWNED BY users.id;

DROP SEQUENCE users_id_seq;

CREATE TABLE all_sequence
(
    table_name VARCHAR(32) PRIMARY KEY ,
    pk_value BIGINT NOT NULL
);