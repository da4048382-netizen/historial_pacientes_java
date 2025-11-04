package pacientes.historial.domain.Service;

import pacientes.historial.domain.Model.DTO.PacienteDTO;
import pacientes.historial.domain.Model.Entity.PacienteEntity;
import pacientes.historial.domain.Repository.PacientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PacienteService {

    @Autowired
    private PacientesRepository pacientesRepository;

    public List<PacienteDTO> getAllPacientes() {
        return pacientesRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<PacienteDTO> getPacienteById(Long id) {
        return pacientesRepository.findById(id).map(this::convertToDTO);
    }

    public PacienteDTO createPaciente(PacienteDTO pacienteDTO) {
        PacienteEntity pacienteEntity = convertToEntity(pacienteDTO);
        PacienteEntity savedPaciente = pacientesRepository.save(pacienteEntity);
        return convertToDTO(savedPaciente);
    }

    public Optional<PacienteDTO> updatePaciente(Long id, PacienteDTO pacienteDTO) {
        if (pacientesRepository.existsById(id)) {
            PacienteEntity pacienteEntity = convertToEntity(pacienteDTO);
            pacienteEntity.setId(id);
            PacienteEntity updatedPaciente = pacientesRepository.save(pacienteEntity);
            return Optional.of(convertToDTO(updatedPaciente));
        }
        return Optional.empty();
    }

    public boolean deletePaciente(Long id) {
        if (pacientesRepository.existsById(id)) {
            pacientesRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<PacienteDTO> getPacientesByNombre(String nombre) {
        return pacientesRepository.findByNombreContainingIgnoreCase(nombre).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PacienteDTO> getPacientesOrderByFechaRegistro() {
        return pacientesRepository.findByOrderByFechaRegistroDesc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private PacienteDTO convertToDTO(PacienteEntity pacienteEntity) {
        PacienteDTO dto = new PacienteDTO();
        dto.setId(pacienteEntity.getId());
        dto.setNombre(pacienteEntity.getNombre());
        dto.setApellidos(pacienteEntity.getApellidos());
        dto.setEdad(pacienteEntity.getEdad());
        dto.setHistorialMedico(pacienteEntity.getHistorialMedico());
        dto.setTratamiento(pacienteEntity.getTratamiento());
        dto.setTratamientoFuturo(pacienteEntity.getTratamientoFuturo());
        dto.setDiagnostico(pacienteEntity.getDiagnostico());
        dto.setFechaRegistro(pacienteEntity.getFechaRegistro());
        return dto;
    }

    private PacienteEntity convertToEntity(PacienteDTO pacienteDTO) {
        PacienteEntity entity = new PacienteEntity();
        entity.setId(pacienteDTO.getId());
        entity.setNombre(pacienteDTO.getNombre());
        entity.setApellidos(pacienteDTO.getApellidos());
        entity.setEdad(pacienteDTO.getEdad());
        entity.setHistorialMedico(pacienteDTO.getHistorialMedico());
        entity.setTratamiento(pacienteDTO.getTratamiento());
        entity.setTratamientoFuturo(pacienteDTO.getTratamientoFuturo());
        entity.setDiagnostico(pacienteDTO.getDiagnostico());
        return entity;
    }
}