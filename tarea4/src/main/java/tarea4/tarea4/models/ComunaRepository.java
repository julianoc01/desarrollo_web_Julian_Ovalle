package tarea4.tarea4.models;


import org.springframework.data.jpa.repository.JpaRepository;
import tarea4.tarea4.models.Comuna;
import java.util.List;

public interface ComunaRepository extends JpaRepository<Comuna, Integer> {

    List<Comuna> findByRegion_Id(Integer regionId);

    Comuna findByNombre(String nombre);

}
