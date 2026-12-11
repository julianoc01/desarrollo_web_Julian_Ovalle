package tarea4.tarea4.controllers;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import tarea4.tarea4.models.Role;
import tarea4.tarea4.models.User;
import tarea4.tarea4.models.UserRepository;
import tarea4.tarea4.services.AppService;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    private final AppService appService;

    public AuthController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        return "registroform";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam("nombre") String nombre,
        @RequestParam("fecha") LocalDateTime fechaRegistro,
        @RequestParam("mail") String mail,
        @RequestParam("comuna") String comuna,
        @RequestParam("telefono") String telefono,
        @RequestParam("contrasena") String contrasena) throws Exception {
        if (userRepository.findByUsername(nombre) != null) {
            return "redirect:/register?error"; // Handle error feedback
        }

        User user = new User();
        user.setUsername(nombre);
        user.setPassword(passwordEncoder.encode(contrasena));
        user.setRole(Role.ROLE_USER);

        appService.handleRegister(
                nombre,
                contrasena,
                mail,
                telefono,
                fechaRegistro,
                comuna
        );

        userRepository.save(user);
        return "redirect:/login";
    }
    @PostMapping("/salir")
    public String salirRoute(){
         
        return "redirect:/logout";
    }

}