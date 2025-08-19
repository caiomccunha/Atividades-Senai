CREATE DATABASE CATALOGO_BIBLIOTECA;

USE CATALOGO_BIBLIOTECA;

CREATE TABLE bibliotecario(
   id BIGINT PRIMARY KEY AUTO_INCREMENT UNIQUE,
   nome VARCHAR(300) not NULL,
   email VARCHAR (300) not NULL
);

CREATE TABLE livros (
    id BIGINT AUTO_INCREMENT UNIQUE PRIMARY KEY,
    titulo VARCHAR (255) not NULL,
    autor VARCHAR (255) not null,
    genero VARCHAR (200) not null,
    status VARCHAR (255) not null,
    dataCadastro date not null,
    bibliotecario_id BIGINT,
    Foreign Key (bibliotecario_id) REFERENCES bibliotecario (id)
);