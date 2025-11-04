package com.pacientes.historial.infrastructure.controller;

import com.pacientes.historial.domain.model.dto.PacienteDTO;
import com.pacientes.historial.domain.model.dto.PacienteRequest;
import com.pacientes.historial.domain.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacientesController {

    private final PacienteService pacienteService;

    @Autowired
    public PacientesController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping
    public ResponseEntity<List<PacienteDTO>> getAllPacientes() {
        return ResponseEntity.ok(pacienteService.getAllPacientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteDTO> getPacienteById(@PathVariable Long id) {
        return pacienteService.getPacienteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<PacienteDTO>> getPacientesByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(pacienteService.getPacientesByNombre(nombre));
    }

    @GetMapping("/apellidos/{apellidos}")
    public ResponseEntity<List<PacienteDTO>> getPacientesByApellidos(@PathVariable String apellidos) {
        return ResponseEntity.ok(pacienteService.getPacientesByApellidos(apellidos));
    }

    @GetMapping("/ordenados")
    public ResponseEntity<List<PacienteDTO>> getPacientesOrdenadosPorApellido() {
        return ResponseEntity.ok(pacienteService.getPacientesOrdenadosPorApellido());
    }

    @PostMapping
    public ResponseEntity<PacienteDTO> createPaciente(@RequestBody PacienteRequest pacienteRequest) {
        PacienteDTO createdPaciente = pacienteService.createPaciente(pacienteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPaciente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteDTO> updatePaciente(@PathVariable Long id, @RequestBody PacienteRequest pacienteRequest) {
        return pacienteService.updatePaciente(id, pacienteRequest)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaciente(@PathVariable Long id) {
        if (pacienteService.deletePaciente(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}