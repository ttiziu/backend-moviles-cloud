package com.moviles.dental.controller;

import com.moviles.dental.dto.PacienteRequest;
import com.moviles.dental.dto.PacienteResponse;
import com.moviles.dental.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "6. Pacientes", description = "Registro de pacientes")
@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {
    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @Operation(summary = "Listar pacientes")
    @GetMapping
    public List<PacienteResponse> listar() {
        return service.listar();
    }

    @Operation(summary = "Obtener paciente por id")
    @GetMapping("/{id}")
    public PacienteResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @Operation(summary = "Crear paciente")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PacienteResponse crear(@Valid @RequestBody PacienteRequest req) {
        return service.crear(req);
    }

    @Operation(summary = "Actualizar paciente")
    @PutMapping("/{id}")
    public PacienteResponse actualizar(@PathVariable Integer id, @Valid @RequestBody PacienteRequest req) {
        return service.actualizar(id, req);
    }

    @Operation(summary = "Eliminar paciente")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
