CREATE DATABASE voting_system;

\c voting_system

CREATE TABLE voters (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    has_voted BOOLEAN DEFAULT FALSE
);

CREATE TABLE candidates (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    vote_count INT DEFAULT 0
);

CREATE TABLE admin (
    id SERIAL PRIMARY KEY,
    username VARCHAR(100),
    password VARCHAR(100)
);

INSERT INTO admin (username, password) VALUES ('admin', 'admin123');
INSERT INTO voters (name, email, password) VALUES ('John Doe', 'john@example.com', '1234');