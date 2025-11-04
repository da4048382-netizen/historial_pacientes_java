package com.pacientes.historial.domain.service;

import com.pacientes.historial.domain.model.PacienteEntity;
import com.pacientes.historial.domain.model.dto.PacienteDTO;
import com.pacientes.historial.domain.model.dto.PacienteRequest;
import com.pacientes.historial.domain.repository.PacientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PacienteService {

    private final PacientesRepository pacientesRepository;

    @Autowired
    public PacienteService(PacientesRepository pacientesRepository) {
        this.pacientesRepository = pacientesRepository;
    }

    public List<PacienteDTO> getAllPacientes() {
        return pacientesRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PacienteDTO> getPacientesByNombre(String nombre) {
        return pacientesRepository.findByNombreContainingIgnoreCase(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PacienteDTO> getPacientesByApellidos(String apellidos) {
        return pacientesRepository.findByApellidosContainingIgnoreCase(apellidos).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PacienteDTO> getPacientesOrdenadosPorApellido() {
        return pacientesRepository.findByOrderByApellidosAsc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<PacienteDTO> getPacienteById(Long id) {
        return pacientesRepository.findById(id)
                .map(this::convertToDTO);
    }

    public PacienteDTO createPaciente(PacienteRequest pacienteRequest) {
        PacienteEntity pacienteEntity = convertToEntity(pacienteRequest);
        PacienteEntity savedPaciente = pacientesRepository.save(pacienteEntity);
        return convertToDTO(savedPaciente);
    }

    public Optional<PacienteDTO> updatePaciente(Long id, PacienteRequest pacienteRequest) {
        return pacientesRepository.findById(id)
                .map(paciente -> {
                    paciente.setNombre(pacienteRequest.getNombre());
                    paciente.setApellidos(pacienteRequest.getApellidos());
                    paciente.setFechaNacimiento(pacienteRequest.getFechaNacimiento());
                    paciente.setHistorialMedico(pacienteRequest.getHistorialMedico());
                    paciente.setTratamiento(pacienteRequest.getTratamiento());
                    paciente.setTratamientoFuturo(pacienteRequest.getTratamientoFuturo());
                    paciente.setDiagnostico(pacienteRequest.getDiagnostico());
                    paciente.setGrupoSanguineo(pacienteRequest.getGrupoSanguineo());
                    paciente.setAlergias(pacienteRequest.getAlergias());
                    paciente.setFechaUltimaVisita(pacienteRequest.getFechaUltimaVisita());
                    return convertToDTO(pacientesRepository.save(paciente));
                });
    }

    public boolean deletePaciente(Long id) {
        if (pacientesRepository.existsById(id)) {
            pacientesRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private PacienteDTO convertToDTO(PacienteEntity pacienteEntity) {
        return new PacienteDTO(
                pacienteEntity.getId(),
                pacienteEntity.getNombre(),
                pacienteEntity.getApellidos(),
                pacienteEntity.getFechaNacimiento(),
                pacienteEntity.getHistorialMedico(),
                pacienteEntity.getTratamiento(),
                pacienteEntity.getTratamientoFuturo(),
                pacienteEntity.getDiagnostico(),
                pacienteEntity.getGrupoSanguineo(),
                pacienteEntity.getAlergias(),
                pacienteEntity.getFechaUltimaVisita(),
                pacienteEntity.getFechaRegistro()
        );
    }

    private PacienteEntity convertToEntity(PacienteRequest pacienteRequest) {
        PacienteEntity pacienteEntity = new PacienteEntity();
        pacienteEntity.setNombre(pacienteRequest.getNombre());
        pacienteEntity.setApellidos(pacienteRequest.getApellidos());
        pacienteEntity.setFechaNacimiento(pacienteRequest.getFechaNacimiento());
        pacienteEntity.setHistorialMedico(pacienteRequest.getHistorialMedico());
        pacienteEntity.setTratamiento(pacienteRequest.getTratamiento());
        pacienteEntity.setTratamientoFuturo(pacienteRequest.getTratamientoFuturo());
        pacienteEntity.setDiagnostico(pacienteRequest.getDiagnostico());
        pacienteEntity.setGrupoSanguineo(pacienteRequest.getGrupoSanguineo());
        pacienteEntity.setAlergias(pacienteRequest.getAlergias());
        pacienteEntity.setFechaUltimaVisita(pacienteRequest.getFechaUltimaVisita());
        pacienteEntity.setFechaRegistro(LocalDate.now());
        return pacienteEntity;
    }
}