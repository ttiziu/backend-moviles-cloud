package com.moviles.dental.controller;

import com.moviles.dental.dto.OdontologoRequest;
import com.moviles.dental.dto.OdontologoResponse;
import com.moviles.dental.service.OdontologoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/odontologos")
public class OdontologoController {
    private final OdontologoService service;

    public OdontologoController(OdontologoService service) {
        this.service = service;
    }

    @GetMapping
    public List<OdontologoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public OdontologoResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OdontologoResponse crear(@Valid @RequestBody OdontologoRequest req) {
        return service.crear(req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public OdontologoResponse actualizar(@PathVariable Integer id, @Valid @RequestBody OdontologoRequest req) {
        return service.actualizar(id, req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
