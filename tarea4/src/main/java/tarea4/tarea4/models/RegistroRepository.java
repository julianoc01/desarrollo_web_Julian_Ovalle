package tarea4.tarea4.models;


import org.springframework.data.jpa.repository.JpaRepository;
import tarea4.tarea4.models.Registro;
import java.util.List;

public interface RegistroRepository extends JpaRepository<Registro, Integer> {

    //List<Registro> findByAvistamiento_IdAndEliminadoFalse(Integer avistamientoId);
    Registro findByAvistamiento_IdAndEliminadoFalse(Integer avistamientoId);

    long countByEliminadoFalse();

    long countByEliminadoTrue();

}
