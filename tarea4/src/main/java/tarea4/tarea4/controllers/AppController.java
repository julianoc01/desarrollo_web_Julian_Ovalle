package tarea4.tarea4.controllers;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import tarea4.tarea4.models.Comuna;
import tarea4.tarea4.services.AppService;

@Controller
public class AppController {
     private final AppService appService;
    public AppController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping("/")
    public String indexRoute(Model model) {
        //List<Map<String, String>> modelData = appService.getAvistamientosData(3);
        //model.addAttribute("data", modelData);
        //return "redirect:/avistamientos";
        return "inicio" ;
    }

    @GetMapping("/avistamientos")
    public String avistamientosRoute(Model model) {
        List<Map<String, String>> modelData = appService.getAvistamientoData();
        model.addAttribute("data", modelData);
        return "tarea4";
    }



    /*@GetMapping("/register")
    public String registerRoute(){

        return "registroform";
    }*/

    @PostMapping("/post-registro") 
    public String postRegisterRoute(@RequestParam("nombre") String nombre,
        @RequestParam("fecha") LocalDateTime fechaRegistro,
        @RequestParam("mail") String mail,
        @RequestParam("comuna") String comuna,
        @RequestParam("telefono") String telefono,
        @RequestParam("contrasena") String contrasena) throws Exception {
        
        appService.handleRegister(
                nombre,
                contrasena,
                mail,
                telefono,
                fechaRegistro,
                comuna
        );



        return "tarea4";
    }

    @PostMapping("/post-avis")
    public String postConfRoute(
        @RequestParam("nombre") String nombre,
        @RequestParam("dia") LocalDateTime dia,
        @RequestParam("ave") String ave,
        @RequestParam("lugar") String lugar,
        @RequestParam("foto") MultipartFile foto,
        @RequestParam("descripcion") String descripcion ) throws Exception {
        
        appService.handlePostRequest(
            nombre,
            dia,
            ave,
            lugar,
            foto,
            descripcion
        );

        return "redirect:/avistamientos"; 
    }



    /*@PostMapping("/elim-regis")
    public String elimRegisRoute(
        @RequestParam("motivo") String motivo,
        @RequestParam("idAvis") Integer iid
        
        ) throws Exception {

            if (motivo == null || motivo.trim().length() <= 5 || motivo.trim().length() >= 200) {
                 return "redirect:/admin/admin-registros?error=motivo";
                }
        
        appService.handleElimRegis(
            motivo.trim(),
            iid
        );

        return "redirect:/admin/admin-registros"; 
    }*/
    @GetMapping("/estadisticas-registros")
    public String estadisticasRoute(){

        return "estadisticas";
    }
    @GetMapping("/estadisticas-registros2")
    public String estadisticas2Route(){

        return "estadistiicas2";
    }





    @GetMapping("/admin-registros")
    public String adminRoute(Model model){
        List<Map<String, String>> modelData = appService.getAvistamientoData();
        model.addAttribute("data", modelData);


        return "redirect:/admin/admin-registros";
    }
    
    @GetMapping("/mensajes-log")
    public String logsRoute(Model model) {
        //List<Map<String, String>> modelData = appService.getLogsData();
        //model.addAttribute("data", modelData);
        return "redirect:/admin/mensajes-log";
    }



}
