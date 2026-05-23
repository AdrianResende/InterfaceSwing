DROP TABLE IF EXISTS produto;

CREATE TABLE produto (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    quantidade INTEGER NOT NULL,
    valor_unitario NUMERIC(10,2) NOT NULL
);

INSERT INTO produto (id, nome, quantidade, valor_unitario) VALUES
(1, 'Caderno Universitário', 25, 18.90),
(2, 'Lápis Preto', 120, 1.20),
(3, 'Borracha Branca', 80, 2.50),
(4, 'Caneta Azul', 60, 3.75),
(5, 'Mochila Escolar', 15, 89.90);

SELECT setval(pg_get_serial_sequence('produto', 'id'), (SELECT COALESCE(MAX(id), 1) FROM produto));