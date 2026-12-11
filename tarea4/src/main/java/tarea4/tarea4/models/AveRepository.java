package tarea4.tarea4.models;

import org.springframework.data.jpa.repository.JpaRepository;
import tarea4.tarea4.models.Ave;
import java.util.Optional;

public interface AveRepository extends JpaRepository<Ave, Integer> {

    Ave findByNombre(String nombre);

}