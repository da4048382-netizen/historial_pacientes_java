|122package com.pacientes.historial.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "pacientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PacienteEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private String apellidos;
    
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    
    @Column(name = "historial_medico", columnDefinition = "TEXT")
    private String historialMedico;
    
    @Column(columnDefinition = "TEXT")
    private String tratamiento;
    
    @Column(name = "tratamiento_futuro", columnDefinition = "TEXT")
    private String tratamientoFuturo;
    
    @Column(columnDefinition = "TEXT")
    private String diagnostico;
    
    @Column(name = "grupo_sanguineo")
    private String grupoSanguineo;
    
    @Column
    private String alergias;
    
    @Column(name = "fecha_ultima_visita")
    private LocalDate fechaUltimaVisita;
    
    @Column(name = "fecha_registro", nullable = false, updatable = false)
    private LocalDate fechaRegistro;
}