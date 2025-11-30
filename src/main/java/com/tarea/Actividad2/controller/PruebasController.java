package com.tarea.Actividad2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PruebasController {
    
    @GetMapping("/pruebas")
    public String showPruebasPage() {
        return "index";
    }
}
