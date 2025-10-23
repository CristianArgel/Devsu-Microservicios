CREATE TABLE persona (
    id UUID PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    genero VARCHAR(10) NOT NULL,
    edad INT NOT NULL CHECK (edad >= 0),
    identificacion VARCHAR(30) UNIQUE NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    telefono VARCHAR(30) NOT NULL
);

CREATE TABLE cliente (
    id UUID PRIMARY KEY,
    persona_id UUID NOT NULL UNIQUE REFERENCES persona(id),
    cliente_id VARCHAR(30) UNIQUE NOT NULL,
    password_hash VARCHAR(200) NOT NULL,
    estado BOOLEAN NOT NULL DEFAULT TRUE
);
