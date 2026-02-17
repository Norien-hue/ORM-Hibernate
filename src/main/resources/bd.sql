-- =====================================================
-- Script para crear la base de datos y tablas
-- Proyecto: Sistema de Gestión de la Tierra Media
-- Motor: PostgreSQL
-- =====================================================

-- 1. Crear la base de datos (si no existe)
CREATE DATABASE "TierraMedia";

-- IMPORTANTE: Ahora debes conectarte a la base de datos "TierraMedia"
-- para ejecutar el resto del script. En psql usa: \c "TierraMedia"
-- En otros clientes, selecciona la base desde la interfaz.

-- 2. Crear tabla de razas
CREATE TABLE razas (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    habilidad_especial VARCHAR(150),
    reino_origen VARCHAR(100),
    esperanza_vida INTEGER
);

-- 3. Crear tabla de personajes
CREATE TABLE personajes (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    edad INTEGER,
    arma_principal VARCHAR(100),
    nivel_poder DOUBLE PRECISION,
    fecha_aparicion DATE,
    raza_id BIGINT,
    CONSTRAINT fk_personajes_raza FOREIGN KEY (raza_id) REFERENCES razas(id) ON DELETE SET NULL,
    CONSTRAINT chk_nivel_poder CHECK (nivel_poder >= 1 AND nivel_poder <= 100)
);

-- 4. Insertar datos de ejemplo
-- Insertar razas
INSERT INTO razas (nombre, habilidad_especial, reino_origen, esperanza_vida) VALUES
('Hobbit', 'Sigilo y resistencia', 'La Comarca', 100),
('Elfo', 'Inmortalidad y visión aguda', 'Rivendel', 999999),
('Humano', 'Adaptabilidad y coraje', 'Gondor', 80),
('Enano', 'Fuerza y artesanía', 'Erebor', 250);

-- Insertar personajes (fechas simplificadas, sin años negativos)
INSERT INTO personajes (nombre, edad, arma_principal, nivel_poder, fecha_aparicion, raza_id) VALUES
('Frodo Bolsón', 50, 'Dardo', 45.0, '2968-09-22', 1),
('Sam Gamyi', 38, 'Dardo', 40.0, '2980-04-06', 1),
('Legolas', 2931, 'Arco élfico', 80.0, '0087-01-01', 2),
('Elrond', 6500, 'Vilya', 94.0, '0500-01-01', 2),  -- Cambio: Elrond en lugar de Galadriel
('Aragorn', 87, 'Andúril', 85.0, '2931-03-01', 3),
('Boromir', 41, 'Espada', 70.0, '2978-01-01', 3),
('Gimli', 139, 'Hacha de batalla', 75.0, '2879-01-01', 4);