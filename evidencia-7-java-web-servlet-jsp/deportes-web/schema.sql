-- Script de creación de la base de datos (PostgreSQL 16)
-- 1) Cree la base deportes_db (pgAdmin: clic derecho en Databases > Create;
--    psql: CREATE DATABASE deportes_db;) y conéctese a ella.
-- 2) Ejecute el resto del script conectado a deportes_db.

CREATE TABLE clientes (
    id                BIGSERIAL    PRIMARY KEY,
    nombres           VARCHAR(80)  NOT NULL,
    apellidos         VARCHAR(80)  NOT NULL,
    correo            VARCHAR(120) NOT NULL UNIQUE,
    telefono          VARCHAR(20),
    contrasena_hash   VARCHAR(200) NOT NULL,
    correo_verificado BOOLEAN      NOT NULL DEFAULT FALSE,
    fecha_registro    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
