package com.moviles.dental.controller;

import com.moviles.dental.dto.ConsultorioRequest;
import com.moviles.dental.dto.ConsultorioResponse;
import com.moviles.dental.service.ConsultorioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultorios")
public class ConsultorioController {
    private final ConsultorioService service;

    public ConsultorioController(ConsultorioService service) {
        this.service = service;
    }

    @GetMapping
    public List<ConsultorioResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ConsultorioResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConsultorioResponse crear(@Valid @RequestBody ConsultorioRequest req) {
        return service.crear(req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ConsultorioResponse actualizar(@PathVariable Integer id, @Valid @RequestBody ConsultorioRequest req) {
        return service.actualizar(id, req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
