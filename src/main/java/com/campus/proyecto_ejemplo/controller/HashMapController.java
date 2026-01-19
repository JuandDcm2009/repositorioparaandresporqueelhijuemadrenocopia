package com.campus.proyecto_ejemplo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HashMapController {

    @GetMapping("/hashmap")
    public String home(Model model) {
        Map<String, Object> datos = new HashMap<>();

        datos.put("mensaje", "Bienvenido a Doc Tops");
        datos.put("nombre", "Ponscio");
        datos.put("profesion", "vende yuca en la plaza");
        
        datos.put("experiencia", 90);
        datos.put("tecnoglogias", new String[]{"Java", "Spring", "Js", "Angular"});
        model.addAttribute("datos", datos);
        return "hashmap";
    }

}
