CREATE DATABASE empresa;

use empresa;

CREATE table usuario(
    id BIGINT PRIMARY key AUTO_INCREMENT unique,
    nome VARCHAR (200) not NULL,
    email VARCHAR (200) not null unique
);

CREATE Table tarefas(
    id BIGINT PRIMARY key AUTO_INCREMENT UNIQUE,
    setor VARCHAR (200) not NULL,
    descricao VARCHAR(500) not NULL,
    prioridade ENUM ('baixa', 'media', 'alta') not NULL,
    cadastro date not NULL,
    status ENUM ('a fazer', 'fazendo', 'concluida'),
    usuario BIGINT,
    Foreign Key (usuario) REFERENCES usuario (id)
);