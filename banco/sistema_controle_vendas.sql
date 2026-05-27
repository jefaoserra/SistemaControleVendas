CREATE DATABASE IF NOT EXISTS sistema_controle_vendas;

USE sistema_controle_vendas;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL,
    senha VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(20),
    email VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS produtos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    quantidade INT NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS vendas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT,
    produto_id INT,
    quantidade INT NOT NULL,
    valor_unitario DECIMAL(10,2) NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL,
    data_venda TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    FOREIGN KEY (produto_id) REFERENCES produtos(id)
);

INSERT INTO usuarios (nome, login, senha)
SELECT 'Administrador', 'admin', '123'
WHERE NOT EXISTS (
    SELECT 1 FROM usuarios WHERE login = 'admin'
);

INSERT INTO clientes (nome, telefone, email)
SELECT 'Maria Silva', '(35) 99999-9999', 'maria@email.com'
WHERE NOT EXISTS (
    SELECT 1 FROM clientes WHERE email = 'maria@email.com'
);

INSERT INTO produtos (nome, valor, quantidade, status)
SELECT 'Açaí 500ml', 18.00, 20, 'Ativo'
WHERE NOT EXISTS (
    SELECT 1 FROM produtos WHERE nome = 'Açaí 500ml'
);