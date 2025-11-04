package pacientes.historial.domain.Model.DTO;

import lombok.Data;
import java.util.Date;

@Data
public class PacienteDTO {
    private Long id;
    private String nombre;
    private String apellidos;
    private Integer edad;
    private String historialMedico;
    private String tratamiento;
    private String tratamientoFuturo;
    private String diagnostico;
    private Date fechaRegistro;
}