package com.pacientes.historial.domain.repository;

import com.pacientes.historial.domain.model.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PacientesRepository extends JpaRepository<PacienteEntity, Long> {
    List<PacienteEntity> findByNombreContainingIgnoreCase(String nombre);
    List<PacienteEntity> findByApellidosContainingIgnoreCase(String apellidos);
    List<PacienteEntity> findByOrderByApellidosAsc();
    List<PacienteEntity> findByDiagnosticoContainingIgnoreCase(String diagnostico);
}