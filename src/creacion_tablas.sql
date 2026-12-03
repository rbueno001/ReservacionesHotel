CREATE DATABASE bd_reservaciones_hotel CHARACTER SET utf8mb4;

USE bd_reservaciones_hotel;

CREATE TABLE t_reservaciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero_habitacion INT NOT NULL,
    nombre_huesped VARCHAR(150) NOT NULL,
    identificacion_huesped VARCHAR(50) NOT NULL,
    telefono_huesped VARCHAR(30) NOT NULL,
    correo_huesped VARCHAR(254) NOT NULL,
    fecha_ingreso DATE NOT NULL,
    fecha_salida DATE NOT NULL,
    CHECK (numero_habitacion BETWEEN 1 AND 50),
    CHECK (fecha_salida > fecha_ingreso)
);