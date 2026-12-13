CREATE DATABASE IF NOT EXISTS levelUp;
USE levelUp;

CREATE TABLE socio (
    rut INT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    telefono INT NOT NULL
);

CREATE TABLE membresia (
    codigo VARCHAR(7) PRIMARY KEY,
    rut_socio INT NOT NULL,
    fecha_inicio DATE NOT NULL,
    duracion_meses INT NOT NULL,
    valor_base DOUBLE NOT NULL,
    estado VARCHAR(20) NOT NULL,
    tipo_plan VARCHAR(20) NOT NULL,
    dias_asistencia INT NULL,
    horario_acceso VARCHAR(20) NULL,
    entrenador_personal BOOLEAN NULL,
    clases_grupales INT NULL,
    FOREIGN KEY (rut_socio) REFERENCES socio(rut)
);

INSERT INTO socio VALUES
(12345678, 'Pedro', 'Soto', 912345678),
(18765432, 'Maria', 'Lopez', 987654321),
(15678901, 'Juan', 'Perez', 923456789);

INSERT INTO membresia VALUES
('M123456', 12345678, '2027-12-15', 1, 20000, 'Pendiente', 'BASICA', 3, 'Mañana', NULL, NULL),
('M234567', 12345678, '2027-12-15', 3, 35000, 'Activa', 'PREMIUM', NULL, NULL, TRUE, 4),
('M345678', 18765432, '2027-12-20', 2, 20000, 'Pendiente', 'BASICA', 4, 'Tarde', NULL, NULL),
('M456789', 15678901, '2027-12-18', 6, 35000, 'Activa', 'PREMIUM', NULL, NULL, FALSE, 5);