package pacientes.historial.domain.Repository;

import pacientes.historial.domain.Model.Entity.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PacientesRepository extends JpaRepository<PacienteEntity, Long> {
    List<PacienteEntity> findByNombreContainingIgnoreCase(String nombre);
    List<PacienteEntity> findByApellidosContainingIgnoreCase(String apellidos);
    List<PacienteEntity> findByOrderByFechaRegistroDesc();
}
