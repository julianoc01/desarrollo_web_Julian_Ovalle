package tarea4.tarea4.models;


import org.springframework.data.jpa.repository.JpaRepository;
import tarea4.tarea4.models.Voluntario;
import java.util.List;
import java.util.Optional;

public interface VoluntarioRepository extends JpaRepository<Voluntario, Integer> {

    Optional<Voluntario> findByEmail(String email);

    List<Voluntario> findByComuna_Id(Integer comunaId);

    Voluntario findByNombre(String nombre);

}
