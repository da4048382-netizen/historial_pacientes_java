package com.pacientes.historial.service;

import pacientes.historial.domain.Model.DTO.PacienteDTO;
import pacientes.historial.domain.Service.PacienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PacienteServiceTest {

    @Autowired
    private PacienteService pacienteService;

    @Test
    void testCreateAndGetPaciente() {
        // Create a new paciente
        PacienteDTO pacienteDTO = new PacienteDTO();
        pacienteDTO.setNombre("Juan");
        pacienteDTO.setApellidos("Perez");
        pacienteDTO.setEdad(30);
        pacienteDTO.setHistorialMedico("Paciente con antecedentes de alergias");
        pacienteDTO.setTratamiento("Antihistamínico");
        pacienteDTO.setTratamientoFuturo("Seguimiento mensual");
        pacienteDTO.setDiagnostico("Rinitis alérgica");

        // Save the paciente
        PacienteDTO savedPaciente = pacienteService.createPaciente(pacienteDTO);

        // Verify it was saved correctly
        assertNotNull(savedPaciente.getId());
        assertEquals("Juan", savedPaciente.getNombre());
        assertEquals("Perez", savedPaciente.getApellidos());

        // Retrieve the paciente
        var retrievedPaciente = pacienteService.getPacienteById(savedPaciente.getId());
        assertTrue(retrievedPaciente.isPresent());
        assertEquals("Juan", retrievedPaciente.get().getNombre());

        // Get all pacientes
        List<PacienteDTO> allPacientes = pacienteService.getAllPacientes();
        assertFalse(allPacientes.isEmpty());
    }
}