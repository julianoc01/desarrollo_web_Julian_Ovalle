package tarea4.tarea4.services;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.springframework.stereotype.Service;

import tarea4.tarea4.models.Avistamiento;
import tarea4.tarea4.models.AvistamientoRepository;
import tarea4.tarea4.models.RegistroRepository;

@Service
public class ApiService {
    
    private final AvistamientoRepository avistamientosRepository;
    private final RegistroRepository registroRepository;
    public ApiService(AvistamientoRepository avistamientosRepository, RegistroRepository registroRepository) {
        this.avistamientosRepository = avistamientosRepository;
        this.registroRepository = registroRepository;
    }

    /*public List<Avistamientos> getAvistamientos(String titleSubString) {
        List<Avistamientos> avistamientos = avistamientosRepository.findAll();
        List<Avistamientos> matchAvistamientos = new ArrayList<Avistamientos>();
        for (Avistamientos conf : avistamientos) {
            if (conf.getNombre().toLowerCase().contains(titleSubString.toLowerCase())) {
                matchAvistamientos.add(conf);
            }
        }
        return matchAvistamientos;
    }*/
    /*public List<Avistamiento> getAvistamientos(String titleSubString) {

    List<Avistamiento> avistamientos =
            avistamientosRepository.findAll();

    List<Avistamiento> matchAvistamientos =
            new ArrayList<>();

    for (Avistamiento avis : avistamientos) {

        if (avis.getVoluntario().getNombre().toLowerCase().contains(titleSubString.toLowerCase())
                || avis.getAve().getNombre().toLowerCase().contains(titleSubString.toLowerCase())
                || avis.getVoluntario().getComuna().getNombre().toLowerCase().contains(titleSubString.toLowerCase())) {

            matchAvistamientos.add(avis);
        }
    }

    return matchAvistamientos;
}*/

public List<Map<String, String>> getAvistamientos(String titleSubString) {

    List<Avistamiento> avistamientos = avistamientosRepository.findAll();
    List<Map<String, String>> matchAvistamientos = new ArrayList<>();

    for (Avistamiento avis : avistamientos) {

        String nombre = avis.getVoluntario().getNombre();
        String ave = avis.getAve().getNombre();
        String comuna = avis.getVoluntario().getComuna().getNombre();

        if (nombre.toLowerCase().contains(titleSubString.toLowerCase())
                || ave.toLowerCase().contains(titleSubString.toLowerCase())
                || comuna.toLowerCase().contains(titleSubString.toLowerCase())) {

            Map<String, String> datos = new HashMap<>();

            datos.put("nombre", nombre);
            datos.put("ave", ave);
            datos.put("comuna", comuna);
            datos.put("dia", avis.getFechaHora().toString());

            matchAvistamientos.add(datos);
        }
    }

    return matchAvistamientos;
}

public Map<String, Long> getEstadisticasRegistros() {

    long activos = registroRepository.countByEliminadoFalse();
    long eliminados = registroRepository.countByEliminadoTrue();

    Map<String, Long> datos = new HashMap<>();

    datos.put("activos", activos);
    datos.put("eliminados", eliminados);

    return datos;
}
}
