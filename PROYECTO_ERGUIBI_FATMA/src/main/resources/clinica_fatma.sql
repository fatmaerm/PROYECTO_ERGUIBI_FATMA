CREATE DATABASE IF NOT EXISTS clinica_fatma;
USE clinica_fatma;

CREATE TABLE IF NOT EXISTS empleado (
  rol        VARCHAR(31)  NOT NULL,
  id         BIGINT       NOT NULL AUTO_INCREMENT,
  apellidos  VARCHAR(150) NOT NULL,
  direccion  VARCHAR(255) DEFAULT NULL,
  email      VARCHAR(100) DEFAULT NULL,
  nifnie     VARCHAR(20)  NOT NULL,
  nombre     VARCHAR(100) NOT NULL,
  password   VARCHAR(100) NOT NULL,
  telefono   VARCHAR(15)  DEFAULT NULL,
  username   VARCHAR(50)  NOT NULL,
  categoria  VARCHAR(1)   DEFAULT NULL,
  numanios   INT          DEFAULT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_empleado_nif (nifnie),
  UNIQUE KEY uk_empleado_username (username)
);

CREATE TABLE IF NOT EXISTS especialidad (
  id     BIGINT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS cirujano_especialidad (
  empleado_id     BIGINT NOT NULL,
  especialidad_id BIGINT NOT NULL,
  PRIMARY KEY (empleado_id, especialidad_id),
  FOREIGN KEY (empleado_id)     REFERENCES empleado(id),
  FOREIGN KEY (especialidad_id) REFERENCES especialidad(id)
);

CREATE TABLE IF NOT EXISTS paciente (
  id                   BIGINT NOT NULL AUTO_INCREMENT,
  direccion            VARCHAR(255) DEFAULT NULL,
  email                VARCHAR(255) DEFAULT NULL,
  fechanac             DATE DEFAULT NULL,
  alergias             LONGTEXT DEFAULT NULL,
  descripcion_historial TEXT DEFAULT NULL,
  num_historia         BIGINT DEFAULT NULL,
  nifnie               VARCHAR(255) DEFAULT NULL,
  nombre               VARCHAR(255) DEFAULT NULL,
  telefono             VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_paciente_historia (num_historia)
);

CREATE TABLE IF NOT EXISTS tratamiento (
  id            BIGINT NOT NULL AUTO_INCREMENT,
  consentimiento BIT(1) NOT NULL,
  fechaini      DATE DEFAULT NULL,
  nombre        VARCHAR(255) DEFAULT NULL,
  paciente_id   BIGINT DEFAULT NULL,
  PRIMARY KEY (id),
  FOREIGN KEY (paciente_id) REFERENCES paciente(id)
);

CREATE TABLE IF NOT EXISTS cita (
  dtype          VARCHAR(31) NOT NULL,
  id             BIGINT NOT NULL AUTO_INCREMENT,
  anotaciones    VARCHAR(255) DEFAULT NULL,
  fechahora      DATETIME(6) DEFAULT NULL,
  duracion       TIME DEFAULT NULL,
  idi            BIGINT DEFAULT NULL,
  idr            BIGINT DEFAULT NULL,
  tratamiento_id BIGINT DEFAULT NULL,
  PRIMARY KEY (id),
  FOREIGN KEY (tratamiento_id) REFERENCES tratamiento(id)
);

-- ===== USUARIOS DE PRUEBA (login = email / contraseña) =====
INSERT IGNORE INTO empleado (rol, nombre, apellidos, telefono, email, nifnie, direccion, username, password, numanios, categoria) VALUES
('SECRETARIADO','Ana','Salas','600000000','ana@clinica.com','11111111A','Calle Falsa 123','ana@clinica.com','1234',5,NULL),
('ENFERMERIA','Juan','Perez','611111111','juan@clinica.com','22222222B','Av. Siempre Viva','juan@clinica.com','1234',NULL,'A'),
('CIRUJANO','Laura','Gomez','633333333','laura@clinica.com','44444444D','Calle Sol 5','laura@clinica.com','1234',NULL,NULL);