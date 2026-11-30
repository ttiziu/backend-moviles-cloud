package com.moviles.dental.controller;

import com.moviles.dental.dto.LoginRequest;
import com.moviles.dental.dto.LoginResponse;
import com.moviles.dental.service.AuthService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "1. Autenticacion", description = "Login: devuelve el token JWT para el boton Authorize")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @Operation(summary = "Iniciar sesion (publico)")
    @SecurityRequirements // no necesita token
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }
}
