package com.moviles.dental.controller;

import com.moviles.dental.dto.NotaClinicaRequest;
import com.moviles.dental.dto.NotaClinicaResponse;
import com.moviles.dental.service.NotaClinicaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@PreAuthorize("hasAnyRole('ADMIN', 'ODONTOLOGO')")
@Tag(name = "8. Notas clinicas", description = "Historial clinico (solo ADMIN y ODONTOLOGO)")
@RestController
@RequestMapping("/api/notas-clinicas")
public class NotaClinicaController {
    private final NotaClinicaService service;

    public NotaClinicaController(NotaClinicaService service) {
        this.service = service;
    }

    @Operation(summary = "Historial de notas de un paciente")
    @GetMapping
    public List<NotaClinicaResponse> listarPorPaciente(@RequestParam Integer pacienteId) {
        return service.listarPorPaciente(pacienteId);
    }

    @Operation(summary = "Obtener nota clinica por id")
    @GetMapping("/{id}")
    public NotaClinicaResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @Operation(summary = "Crear nota clinica")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotaClinicaResponse crear(@Valid @RequestBody NotaClinicaRequest req) {
        return service.crear(req);
    }

    @Operation(summary = "Actualizar nota clinica")
    @PutMapping("/{id}")
    public NotaClinicaResponse actualizar(@PathVariable Integer id, @Valid @RequestBody NotaClinicaRequest req) {
        return service.actualizar(id, req);
    }

    @Operation(summary = "Eliminar nota clinica")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
