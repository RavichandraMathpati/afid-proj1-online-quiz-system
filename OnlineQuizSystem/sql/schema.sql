-- Online Quiz System - Database Schema (MySQL)

CREATE DATABASE IF NOT EXISTS quiz_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE quiz_db;

-- Drop tables if they already exist (in correct order due to FK)
DROP TABLE IF EXISTS scores;
DROP TABLE IF EXISTS questions;
DROP TABLE IF EXISTS users;

-- Users table
CREATE TABLE users (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    username  VARCHAR(100) NOT NULL UNIQUE,
    password  VARCHAR(100) NOT NULL
) ENGINE=InnoDB;

-- Questions table
CREATE TABLE questions (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    question       TEXT          NOT NULL,
    optionA        VARCHAR(100)  NOT NULL,
    optionB        VARCHAR(100)  NOT NULL,
    optionC        VARCHAR(100)  NOT NULL,
    optionD        VARCHAR(100)  NOT NULL,
    correctAnswer  CHAR(1)       NOT NULL
) ENGINE=InnoDB;

-- Scores table
CREATE TABLE scores (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    user_id  INT NOT NULL,
    score    INT NOT NULL,
    CONSTRAINT fk_scores_user
        FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- Optional: sample questions to try the quiz right away
INSERT INTO questions (question, optionA, optionB, optionC, optionD, correctAnswer) VALUES
('Which language runs on the JVM?',          'Python', 'Java',   'Ruby',     'C++',       'B'),
('Which keyword is used to inherit a class in Java?', 'extends', 'implements', 'inherits', 'super', 'A'),
('Which JDBC interface is used to execute parameterized SQL?', 'Statement', 'Connection', 'PreparedStatement', 'ResultSet', 'C'),
('Default port for MySQL is?',               '3306',   '5432',   '1521',     '8080',      'A'),
('Which method is used to get a Connection from DriverManager?', 'getConnect()', 'connect()', 'getConnection()', 'newConnection()', 'C');
