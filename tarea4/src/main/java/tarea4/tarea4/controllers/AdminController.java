package tarea4.tarea4.controllers;


import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import tarea4.tarea4.models.User;
import tarea4.tarea4.models.UserRepository;
import tarea4.tarea4.services.AppService;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
// @PreAuthorize("hasAuthority('ROLE_ADMIN')") --> Es lo mismo!
public class AdminController {

    private final UserRepository userRepository;
    private final AppService appService;

    public AdminController(UserRepository userRepository, AppService appService) {
        this.userRepository = userRepository;
        this.appService = appService;
    }

    @GetMapping("/")
    public String listUsers(Model model) {
        //List<User> users = userRepository.findAll();
        //model.addAttribute("users", users);
        return "admin";
    }

    @GetMapping("/admin-registros")
    public String adminRoute(Model model){
        List<Map<String, String>> modelData = appService.getAvistamientoData();
        model.addAttribute("data", modelData);


        return "admin";
    }

    @PostMapping("/elim-regis")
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
    }

    @GetMapping("/mensajes-log")
    public String logsRoute(Model model) {
        List<Map<String, String>> modelData = appService.getLogsData();
        model.addAttribute("data", modelData);
        return "log";
    }


}