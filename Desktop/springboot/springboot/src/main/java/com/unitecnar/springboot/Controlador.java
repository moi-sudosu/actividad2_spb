package com.unitecnar.springboot;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Controlador {

    // Ruta 1: Raíz (/) redirige al template 'home'
    @GetMapping("/")
    public String ruta1() {
        return "home"; 
    }

    // Ruta 2: Pruebas (/pruebas) redirige al template 'index' (la página tradicional)
    @GetMapping("/pruebas")
    public String pruebas() {
        return "index";
    }
}