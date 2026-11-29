CREATE TABLE IF NOT EXISTS cliente (
        id    SERIAL PRIMARY KEY,
        nome  VARCHAR(100) NOT NULL,
        email VARCHAR(120) UNIQUE NOT NULL
    );

CREATE TABLE IF NOT EXISTS recurso (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    capacidade INT
    );

CREATE TABLE IF NOT EXISTS reserva (
    id SERIAL PRIMARY KEY,
    cliente_id INT NOT NULL REFERENCES cliente(id),
    recurso_id INT NOT NULL REFERENCES recurso(id),
    inicio TIMESTAMP NOT NULL,
    fim TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ATIVA',
    CHECK (fim > inicio)
    );