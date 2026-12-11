-- PostgreSQL 16. Ejecutar conectado a deportes_db.
CREATE TABLE IF NOT EXISTS clientes (
 id BIGSERIAL PRIMARY KEY, nombres VARCHAR(80) NOT NULL,
 apellidos VARCHAR(80) NOT NULL, correo VARCHAR(120) NOT NULL UNIQUE,
 telefono VARCHAR(20), contrasena_hash VARCHAR(200) NOT NULL,
 correo_verificado BOOLEAN NOT NULL DEFAULT FALSE,
 fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
