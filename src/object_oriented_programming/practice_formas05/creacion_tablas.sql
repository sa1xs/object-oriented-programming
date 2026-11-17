-- ============================================================
-- ProyectoFormas - Práctica POO
-- Archivo: creacion_tablas.sql
-- Objetivo: definir las tablas MySQL de las 11 clases concretas.
-- Fuente: clases Java de practice_formas05 en el repositorio.
--
-- IMPORTANTE: archivo de preparación. NO EJECUTAR todavía.
-- El profesor indicó que las tablas se revisarán en clase.
-- Las tablas se crean primero para las figuras independientes
-- y después para los cuerpos que poseen claves foráneas.
-- ============================================================

-- Base de datos local del ejercicio.
CREATE DATABASE IF NOT EXISTS proyecto_formas
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE proyecto_formas;

-- ============================================================
-- FIGURAS PLANAS
-- Cada tabla incluye un ID único, aunque la clase Java no lo
-- tenga como atributo. Se almacenan las medidas relevantes.
-- ============================================================

-- Circulo.java: atributo radio.
CREATE TABLE IF NOT EXISTS circulos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    radio DOUBLE NOT NULL
) ENGINE = InnoDB;

-- Rectangulo.java: atributos base y altura.
CREATE TABLE IF NOT EXISTS rectangulos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    base DOUBLE NOT NULL,
    altura DOUBLE NOT NULL
) ENGINE = InnoDB;

-- Cuadrado.java: usa un solo lado, aunque hereda de Rectangulo.
CREATE TABLE IF NOT EXISTS cuadrados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lado DOUBLE NOT NULL
) ENGINE = InnoDB;

-- Rombo.java: diagonales mayor y menor.
CREATE TABLE IF NOT EXISTS rombos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    diagonal_mayor DOUBLE NOT NULL,
    diagonal_menor DOUBLE NOT NULL
) ENGINE = InnoDB;

-- Equilatero.java: los tres lados tienen la misma longitud.
CREATE TABLE IF NOT EXISTS equilateros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lado DOUBLE NOT NULL
) ENGINE = InnoDB;

-- Isosceles.java: dos lados iguales y una base diferente.
CREATE TABLE IF NOT EXISTS isosceles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lado_igual DOUBLE NOT NULL,
    base DOUBLE NOT NULL
) ENGINE = InnoDB;

-- Escaleno.java: tres lados con longitudes distintas.
CREATE TABLE IF NOT EXISTS escalenos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lado_a DOUBLE NOT NULL,
    lado_b DOUBLE NOT NULL,
    lado_c DOUBLE NOT NULL
) ENGINE = InnoDB;

-- ============================================================
-- CUERPOS GEOMÉTRICOS
-- Las referencias entre objetos Java se representan mediante
-- FOREIGN KEY hacia los ID de las tablas correspondientes.
-- ============================================================

-- Esfera.java: atributo radio.
CREATE TABLE IF NOT EXISTS esferas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    radio DOUBLE NOT NULL
) ENGINE = InnoDB;

-- Cubo.java: atributo cara, de tipo Cuadrado.
CREATE TABLE IF NOT EXISTS cubos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_cara INT NOT NULL,
    CONSTRAINT fk_cubo_cara
        FOREIGN KEY (id_cara) REFERENCES cuadrados(id)
) ENGINE = InnoDB;

-- Tetraedro.java: atributo cara, de tipo Equilatero.
CREATE TABLE IF NOT EXISTS tetraedros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_cara INT NOT NULL,
    CONSTRAINT fk_tetraedro_cara
        FOREIGN KEY (id_cara) REFERENCES equilateros(id)
) ENGINE = InnoDB;

-- Cilindro.java: base (Circulo) y lateral (Rectangulo).
CREATE TABLE IF NOT EXISTS cilindros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_base INT NOT NULL,
    id_lateral INT NOT NULL,
    CONSTRAINT fk_cilindro_base
        FOREIGN KEY (id_base) REFERENCES circulos(id),
    CONSTRAINT fk_cilindro_lateral
        FOREIGN KEY (id_lateral) REFERENCES rectangulos(id)
) ENGINE = InnoDB;

-- ============================================================
-- COMPROBACIONES PARA CUANDO EL PROFESOR AUTORICE EJECUTAR
-- (solo consulta; no ejecutar todavía)
-- ============================================================
-- SHOW TABLES;
-- SHOW CREATE TABLE cubos;
-- SHOW CREATE TABLE tetraedros;
-- SHOW CREATE TABLE cilindros;
