CREATE DATABASE IF NOT EXISTS sportbook_db;
USE sportbook_db;

CREATE TABLE IF NOT EXISTS espacios (
    id_espacio INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    precio_hora INT NOT NULL
);

CREATE TABLE IF NOT EXISTS reservas (
    id_reserva INT AUTO_INCREMENT PRIMARY KEY,
    nombre_cliente VARCHAR(100) NOT NULL,
    rut_cliente VARCHAR(20) NOT NULL,
    fecha DATE NOT NULL,
    hora_inicio TIME NOT NULL,
    horas_duracion INT NOT NULL,
    total_pagar INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'CONFIRMADA',
    id_espacio INT NOT NULL,
    CONSTRAINT fk_reservas_espacio FOREIGN KEY (id_espacio) REFERENCES espacios(id_espacio)
);

INSERT INTO espacios (id_espacio, nombre, tipo, precio_hora) VALUES
(1, 'Cancha Fútbol 7 - Norte', 'Fútbol', 25000),
(2, 'Cancha Fútbol 7 - Sur', 'Fútbol', 25000),
(3, 'Cancha Tenis 1 - Arcilla', 'Tenis', 15000)
ON DUPLICATE KEY UPDATE nombre = VALUES(nombre), tipo = VALUES(tipo), precio_hora = VALUES(precio_hora);

INSERT INTO reservas (id_reserva, nombre_cliente, rut_cliente, fecha, hora_inicio, horas_duracion, total_pagar, estado, id_espacio) VALUES
(1, 'Carlos Muñoz', '18.456.789-2', '2026-12-20', '18:00:00', 2, 50000, 'CONFIRMADA', 1),
(2, 'Ana Torres', '19.234.567-K', '2026-12-21', '10:00:00', 1, 15000, 'CONFIRMADA', 3)
ON DUPLICATE KEY UPDATE nombre_cliente = VALUES(nombre_cliente), estado = VALUES(estado);