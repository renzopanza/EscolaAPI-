-- Script para criar o banco de dados "escola"
CREATE DATABASE escola
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Script para criar tabela "aluno"
CREATE TABLE aluno (
    matricula INT          NOT NULL PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    idade     INT          NOT NULL,
    email     VARCHAR(100) NOT NULL UNIQUE
)

-- Script para inserir dados na tabela "aluno"
insert into aluno (matricula, nome, idade, email) values
    (1001, 'Ana Carolina Silva',     20, 'ana.silva@escola.com'),
    (1002, 'Bruno Henrique Costa',   22, 'bruno.costa@escola.com'),
    (1003, 'Carla Mendes Oliveira',  19, 'carla.mendes@escola.com'),
    (1004, 'Daniel Souza Pereira',   21, 'daniel.souza@escola.com'),
    (1005, 'Eduarda Lima Rocha',     23, 'eduarda.lima@escola.com');

-- Verificando se os dados foram inseridos corretamente na tabela
select * from aluno a