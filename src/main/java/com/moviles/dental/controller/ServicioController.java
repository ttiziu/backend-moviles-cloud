package com.moviles.dental.controller;

import com.moviles.dental.dto.ServicioRequest;
import com.moviles.dental.dto.ServicioResponse;
import com.moviles.dental.service.ServicioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "5. Servicios", description = "Tratamientos y sus precios. Escritura: ADMIN")
@RestController
@RequestMapping("/api/servicios")
public class ServicioController {
    private final ServicioService service;

    public ServicioController(ServicioService service) {
        this.service = service;
    }

    @Operation(summary = "Listar servicios")
    @GetMapping
    public List<ServicioResponse> listar() {
        return service.listar();
    }

    @Operation(summary = "Obtener servicio por id")
    @GetMapping("/{id}")
    public ServicioResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @Operation(summary = "Crear servicio")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicioResponse crear(@Valid @RequestBody ServicioRequest req) {
        return service.crear(req);
    }

    @Operation(summary = "Actualizar servicio")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ServicioResponse actualizar(@PathVariable Integer id, @Valid @RequestBody ServicioRequest req) {
        return service.actualizar(id, req);
    }

    @Operation(summary = "Eliminar servicio")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
