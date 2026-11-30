package com.moviles.dental.controller;

import com.moviles.dental.dto.OdontologoRequest;
import com.moviles.dental.dto.OdontologoResponse;
import com.moviles.dental.service.OdontologoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "3. Odontologos", description = "Datos profesionales de un usuario con rol ODONTOLOGO. Escritura: ADMIN")
@RestController
@RequestMapping("/api/odontologos")
public class OdontologoController {
    private final OdontologoService service;

    public OdontologoController(OdontologoService service) {
        this.service = service;
    }

    @Operation(summary = "Listar odontologos")
    @GetMapping
    public List<OdontologoResponse> listar() {
        return service.listar();
    }

    @Operation(summary = "Obtener odontologo por id")
    @GetMapping("/{id}")
    public OdontologoResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @Operation(summary = "Crear odontologo")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OdontologoResponse crear(@Valid @RequestBody OdontologoRequest req) {
        return service.crear(req);
    }

    @Operation(summary = "Actualizar odontologo")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public OdontologoResponse actualizar(@PathVariable Integer id, @Valid @RequestBody OdontologoRequest req) {
        return service.actualizar(id, req);
    }

    @Operation(summary = "Eliminar odontologo")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
