CREATE DATABASE IF NOT EXISTS bancosingleton;
USE bancosingleton;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL
);
INSERT INTO usuarios (nome) VALUES 
('Vinicius'),
('Ronaldo');