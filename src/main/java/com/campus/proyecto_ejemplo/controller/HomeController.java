package com.campus.proyecto_ejemplo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;


@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("mensaje", "¡Bienvenido a mi aplicación con Spring Boot!");
        return "index"; // Carga la plantilla index.html desde src/main/resources/templates/S
    }

}
