package com.moviles.dental.controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Abrir el dominio raiz lleva directo a Swagger. */
@Hidden
@Controller
public class InicioController {
    @GetMapping("/")
    public String inicio() {
        return "redirect:/swagger-ui.html";
    }
}
