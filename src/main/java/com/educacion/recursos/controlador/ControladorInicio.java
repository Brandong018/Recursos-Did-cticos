package com.educacion.recursos.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ControladorInicio {

    @GetMapping("/")
    public String home() {
        return "redirect:/recursos";
    }

    // AGREGA ESTO PARA EL EJERCICIO 3
    @GetMapping("/login")
    public String login() {
        return "login"; // Esto buscará el archivo src/main/resources/templates/login.html
    }
}