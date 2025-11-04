package com.pacientes.historial.domain.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PacienteDTO {
    private Long id;
    private String nombre;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String historialMedico;
    private String tratamiento;
    private String tratamientoFuturo;
    private String diagnostico;
    private String grupoSanguineo;
    private String alergias;
    private LocalDate fechaUltimaVisita;
    private LocalDate fechaRegistro;
}