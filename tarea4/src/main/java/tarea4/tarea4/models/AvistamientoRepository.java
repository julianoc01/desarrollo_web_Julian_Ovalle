package tarea4.tarea4.models;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tarea4.tarea4.models.Avistamiento;
import java.util.List;

public interface AvistamientoRepository extends JpaRepository<Avistamiento, Integer> {

    List<Avistamiento> findByVoluntario_Id(Integer voluntarioId);

    List<Avistamiento> findByAve_Id(Integer aveId);

    List<Avistamiento> findByVoluntario_Comuna_Nombre(String comuna);

    List<Avistamiento> findAllByOrderByIdDesc();

}
