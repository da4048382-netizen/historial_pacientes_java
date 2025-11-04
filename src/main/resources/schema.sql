-- Crear tabla de pacientes
CREATE TABLE IF NOT EXISTS pacientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE,
    historial_medico TEXT,
    tratamiento TEXT,
    tratamiento_futuro TEXT,
    diagnostico TEXT,
    grupo_sanguineo VARCHAR(10),
    alergias TEXT,
    fecha_ultima_visita DATE,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);