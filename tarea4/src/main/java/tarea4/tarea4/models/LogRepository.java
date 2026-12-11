package tarea4.tarea4.models;


import org.springframework.data.jpa.repository.JpaRepository;
import tarea4.tarea4.models.Log;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tarea4.tarea4.models.Avistamiento;
import java.util.List;

public interface LogRepository extends JpaRepository<Log, Long> {

    List<Log> findAllByOrderByIdDesc();
}
