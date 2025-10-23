-- Bases de datos postgres
CREATE DATABASE ms_identity;
CREATE DATABASE ms_account;

-- Usuarios (roles)
CREATE USER ms_identity_user WITH PASSWORD 'ms_identity_pass';
CREATE USER ms_account_user  WITH PASSWORD 'ms_account_pass';

-- Permisos y propietarios
GRANT ALL PRIVILEGES ON DATABASE ms_identity TO ms_identity_user;
GRANT ALL PRIVILEGES ON DATABASE ms_account  TO ms_account_user;

ALTER DATABASE ms_identity OWNER TO ms_identity_user;
ALTER DATABASE ms_account  OWNER TO ms_account_user;


-- Tablas BD ms_identity
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS persona (
  id              UUID PRIMARY KEY,
  nombre          VARCHAR(120) NOT NULL,
  genero          VARCHAR(20)  NOT NULL,
  edad            INT          NOT NULL,
  identificacion  VARCHAR(50)  UNIQUE NOT NULL,
  direccion       VARCHAR(200) NOT NULL,
  telefono        VARCHAR(50)  NOT NULL
);

CREATE TABLE IF NOT EXISTS cliente (
  id            UUID PRIMARY KEY,
  persona_id    UUID UNIQUE REFERENCES persona(id),
  cliente_id    VARCHAR(30) UNIQUE NOT NULL,
  password_hash VARCHAR(200) NOT NULL,
  estado        BOOLEAN NOT NULL
);


--Tablas BD ms_account
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS cliente_view (
    cliente_id VARCHAR(30) PRIMARY KEY,
    nombre     VARCHAR(120) NOT NULL,
    estado     BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS cuenta (
    numero_cuenta VARCHAR(20) PRIMARY KEY,
    tipo          VARCHAR(20) NOT NULL CHECK (tipo IN ('Ahorros','Corriente')),
    saldo         DECIMAL(15,2) NOT NULL,
    estado        BOOLEAN NOT NULL DEFAULT TRUE,
    cliente_id    VARCHAR(30) NOT NULL REFERENCES cliente_view(cliente_id)
);

CREATE TABLE IF NOT EXISTS movimiento (
    id               UUID PRIMARY KEY,
    fecha            TIMESTAMP NOT NULL,
    numero_cuenta    VARCHAR(20) NOT NULL REFERENCES cuenta(numero_cuenta),
    tipo             VARCHAR(20) NOT NULL CHECK (tipo IN ('Deposito','Retiro')),
    valor            DECIMAL(15,2) NOT NULL,
    saldo_resultante DECIMAL(15,2) NOT NULL
);



