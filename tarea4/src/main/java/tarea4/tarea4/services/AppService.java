package tarea4.tarea4.services;


import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.springframework.web.multipart.MultipartFile;

import tarea4.tarea4.models.AveRepository;
import tarea4.tarea4.models.Avistamiento;
import tarea4.tarea4.models.AvistamientoRepository;
import tarea4.tarea4.models.Comuna;
import tarea4.tarea4.models.ComunaRepository;
import tarea4.tarea4.models.Log;
import tarea4.tarea4.models.LogRepository;
import tarea4.tarea4.models.Registro;
import tarea4.tarea4.models.RegistroRepository;
import tarea4.tarea4.models.Voluntario;
import tarea4.tarea4.models.VoluntarioRepository;
import tarea4.tarea4.models.Ave; 


@Service
public class AppService {

    private final String pathStatic;
    private final AvistamientoRepository avistamientoRepository;
    private final VoluntarioRepository voluntarioRepository;
    private final ComunaRepository comunaRepository;
    private final AveRepository aveRepository;
    private final RegistroRepository registroRepository;
    private final LogRepository logRepository;
    

    public AppService(AvistamientoRepository avistamientoRepository, VoluntarioRepository voluntarioRepository, ComunaRepository comunaRepository, AveRepository aveRepository, RegistroRepository registroRepository, LogRepository logRepository) throws IOException {
        this.avistamientoRepository = avistamientoRepository;
        this.voluntarioRepository = voluntarioRepository;
        this.comunaRepository = comunaRepository;
        this.aveRepository = aveRepository;
        this.registroRepository = registroRepository;
        this.logRepository = logRepository;
        // Dynamically resolve the absolute path for the static directory
        Path staticDir = Paths.get(ResourceUtils.getFile("classpath:static").getAbsolutePath());
        this.pathStatic = staticDir.toString();
        System.out.println("Static path resolved to: " + this.pathStatic);
    }


    public List<Map<String, String>> getAvistamientoData() {
        //List<Avistamiento> Avistamientos = avistamientoRepository.findAllByOrderByIdDesc(PageRequest.of(0, pageSize)).getContent();
        List<Avistamiento> Avistamientos = avistamientoRepository.findAllByOrderByIdDesc();
        List<Map<String, String>> AvistamientosData = new ArrayList<>();
        
        for (Avistamiento conf : Avistamientos) {
            if (registroRepository.findByAvistamiento_IdAndEliminadoFalse(conf.getId()) != null) {
                
            
            Map<String, String> avisData = new HashMap<>();
            avisData.put("id", conf.getId().toString());
            avisData.put("nombre", conf.getVoluntario().getNombre());
            avisData.put("dia", conf.getFechaHora().toString());
            avisData.put("ave", conf.getAve().getNombre());
            avisData.put("lugar", conf.getLugar());
            avisData.put("descripcion", conf.getDescripcion());

            
            Integer iid = conf.getId();
            
            Registro registro = registroRepository.findByAvistamiento_IdAndEliminadoFalse(iid);
            avisData.put("mail", conf.getVoluntario().getEmail());
            avisData.put("comuna", conf.getVoluntario().getComuna().getNombre());
            avisData.put("image_filename", registro.getRutaArchivo());

            AvistamientosData.add(avisData);
            }
        }
        return AvistamientosData;


    }


    public void handlePostRequest(
        String nombre,
        LocalDateTime dia,
        String ave,
        String lugar,
        MultipartFile foto,
        String descripcion) throws Exception {

       

        if ( true) {

            String _originalFilename = foto.getOriginalFilename();
            if (_originalFilename == null || _originalFilename.isEmpty()) {
                throw new IllegalArgumentException("File name is empty.");
            }

            // Generate unique filename
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(_originalFilename.getBytes("UTF-8"));
            byte[] hash = md.digest();
            String _filename;
            try (Formatter formatter = new Formatter()) {
                for (byte b : hash) {
                    formatter.format("%02x", b);
                }
                _filename = formatter.toString();
            }

            String _extension = _originalFilename.substring(_originalFilename.lastIndexOf('.') + 1).toLowerCase();
            if (!_extension.matches("jpg|jpeg|png|gif")) {
                throw new IllegalArgumentException("Invalid file extension: " + _extension);
            }

            String imgFilename = _filename + "." + _extension;
            String relativePathImg = "/uploads/" + imgFilename;
            String finalPath = pathStatic + relativePathImg;

            System.out.println("Final image path: " + finalPath);

            // Ensure the uploads directory exists
            Path directoryPath = Paths.get(pathStatic + "/uploads");
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
                System.out.println("Uploads directory created.");
            }

            // Save the image file
            Path path = Paths.get(finalPath);
            try (InputStream inputStream = foto.getInputStream()) {
                Files.copy(inputStream, path, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("File successfully saved at: " + path.toAbsolutePath());
            } catch (IOException e) {
                throw new RuntimeException("Failed to save the image file.", e);
            }

            Ave avee = aveRepository.findByNombre(ave);
            Voluntario voluntarioo = voluntarioRepository.findByNombre(nombre);


            // Save the confession in the database
            Avistamiento Avistamiento = new Avistamiento(
            voluntarioo,
            avee,
            dia,
            lugar,
            descripcion);
            avistamientoRepository.save(Avistamiento);
            Registro Registro = new Registro(
                relativePathImg,
                imgFilename,
                Avistamiento
            );
            registroRepository.save(Registro);


            System.out.println("Avistamiento saved successfully.");
        } //else {
           // throw new IllegalArgumentException("Avistamiento validation failed.");
        //}
    }

    public void handleRegister(
            String nombre,
            String contrasena,
            String email,
            String telefono,
            LocalDateTime fechaRegistro,
            String comuna) throws Exception{

                Comuna comunaa = comunaRepository.findByNombre(comuna);


                Voluntario newVoluntario = new Voluntario(
                nombre,
                contrasena,
                email,
                telefono,
                fechaRegistro,
                comunaa);
                
                voluntarioRepository.save(newVoluntario);

            }




    public void handleElimRegis(
            String motivo,
            Integer idAvis) throws Exception{

                Registro registro = registroRepository.findByAvistamiento_IdAndEliminadoFalse(idAvis);
                registro.setEliminado(true);
                registroRepository.save(registro);

                String msj = "Eliminado registro " + idAvis + " por usuario admin, motivo: " + motivo;


                Log newLog = new Log(msj);
                
                logRepository.save(newLog);

            }

    public List<Map<String, String>> getLogsData() {
        //List<Avistamiento> Avistamientos = avistamientoRepository.findAllByOrderByIdDesc(PageRequest.of(0, pageSize)).getContent();
        List<Log> Avistamientos = logRepository.findAllByOrderByIdDesc();
        List<Map<String, String>> AvistamientosData = new ArrayList<>();
        
        for (Log conf : Avistamientos) {
            
            Map<String, String> avisData = new HashMap<>();
            avisData.put("id", conf.getId().toString());
            avisData.put("motivo", conf.getMensaje());
            avisData.put("fecha", conf.getFecha().toString());
            

            AvistamientosData.add(avisData);
            }
        
        return AvistamientosData;
    }


    
}
