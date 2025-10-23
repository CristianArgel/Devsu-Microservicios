DROP TABLE IF EXISTS movimiento;
DROP TABLE IF EXISTS cuenta;
DROP TABLE IF EXISTS cliente_view;

CREATE TABLE cliente_view (
    cliente_id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100),
    estado BOOLEAN
);

CREATE TABLE cuenta (
    numero_cuenta VARCHAR(50) PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,
    saldo NUMERIC(15,2) NOT NULL,
    estado BOOLEAN NOT NULL,
    cliente_id VARCHAR(50) NOT NULL,
    CONSTRAINT fk_cuenta_cliente FOREIGN KEY (cliente_id)
        REFERENCES cliente_view (cliente_id)
);

CREATE TABLE movimiento (
    id UUID PRIMARY KEY,
    numero_cuenta VARCHAR(50),
    tipo VARCHAR(20),
    valor NUMERIC(15,2),
    saldo_resultante NUMERIC(15,2),
    fecha TIMESTAMP,
    CONSTRAINT fk_mov_cuenta FOREIGN KEY (numero_cuenta)
        REFERENCES cuenta (numero_cuenta)
);
