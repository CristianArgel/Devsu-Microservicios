CREATE TABLE cliente_view (
    cliente_id VARCHAR(30) PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    estado BOOLEAN NOT NULL
);

CREATE TABLE cuenta (
    numero_cuenta VARCHAR(20) PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL CHECK (tipo IN ('Ahorros','Corriente')),
    saldo DECIMAL(15,2) NOT NULL,
    estado BOOLEAN NOT NULL DEFAULT TRUE,
    cliente_id VARCHAR(30) NOT NULL REFERENCES cliente_view(cliente_id)
);

CREATE TABLE movimiento (
    id UUID PRIMARY KEY,
    fecha TIMESTAMP NOT NULL,
    numero_cuenta VARCHAR(20) NOT NULL REFERENCES cuenta(numero_cuenta),
    tipo VARCHAR(20) NOT NULL CHECK (tipo IN ('Deposito','Retiro')),
    valor DECIMAL(15,2) NOT NULL,
    saldo_resultante DECIMAL(15,2) NOT NULL
);
