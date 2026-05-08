-- Cria o banco de dados (se não existir)


CREATE DATABASE IF NOT EXISTS sistemapedidos
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Seleciona o banco para uso
USE sistemapedidos;

CREATE TABLE IF NOT EXISTS categoria (
id BIGINT not null AUTO_INCREMENT,
nome VARCHAR(100) NOT NULL UNIQUE,
PRIMARY KEY (id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;;

-- Insere alguns registros de exemplo
INSERT INTO categoria (nome) VALUES
    ('Roupa'),import java.util.List;

public class TesteCategoriaProduto {
    public static void main(String[] args) throws SQLException {
        try {
            CategoriaDAOJdbcImpl categoriaDAO = new CategoriaDAOJdbcImpl();
            ProdutoDAOJdbcImpl produtoDAO = new ProdutoDAOJdbcImpl();

            Categoria categoria = new Categoria();
            categoria.setNome("Casacos");
            categoriaDAO.create(categoria);

            categoria.setNome("Celular");
            categoriaDAO.create(categoria);

    ('Eletronico'),
    ('Perecivel');

-- Cria a tabela produto
CREATE TABLE IF NOT EXISTS produto (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    preco DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (id),
    categoria_id BIGINT NOT NULL,
FOREIGN KEY (categoria_id) REFERENCES categoria(id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

-- Insere alguns registros de exemplo
INSERT INTO produto (nome, preco,categoria_id) VALUES
    ('Notebook Dell', 3500.00,1),
    ('Mouse Gamer', 149.90,2),
    ('Teclado Mecânico', 299.99,3),
    ('Monitor 24"', 899.00,2),
    ('Webcam Full HD', 220.50,1);

CREATE TABLE IF NOT EXISTS cliente (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

-- Insere alguns registros de exemplo
INSERT INTO cliente (nome) VALUES
    ('Adrian'),
    ('Orlando'),
    ('Jhimy'),
    ('Gabriel'),
    ('João');



-- (Opcional) Verifique se os dados foram inseridos
-- SELECT * FROM produto;
