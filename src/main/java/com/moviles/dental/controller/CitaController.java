package com.moviles.dental.controller;

import com.moviles.dental.dto.CambioEstadoCitaRequest;
import com.moviles.dental.dto.CitaRequest;
import com.moviles.dental.dto.CitaResponse;
import com.moviles.dental.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "7. Citas", description = "Agenda. No permite cruces de horario por odontologo ni por consultorio")
@RestController
@RequestMapping("/api/citas")
public class CitaController {
    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @Operation(summary = "Listar citas (filtros opcionales: fecha, odontologoId, pacienteId)")
    @GetMapping
    public List<CitaResponse> listar(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                                     @RequestParam(required = false) Integer odontologoId,
                                     @RequestParam(required = false) Integer pacienteId) {
        return service.listar(fecha, odontologoId, pacienteId);
    }

    @Operation(summary = "Obtener cita por id")
    @GetMapping("/{id}")
    public CitaResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @Operation(summary = "Crear cita")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CitaResponse crear(@Valid @RequestBody CitaRequest req) {
        return service.crear(req);
    }

    @Operation(summary = "Actualizar cita")
    @PutMapping("/{id}")
    public CitaResponse actualizar(@PathVariable Integer id, @Valid @RequestBody CitaRequest req) {
        return service.actualizar(id, req);
    }

    @Operation(summary = "Confirmar, marcar ATENDIDA o CANCELAR (con motivo)")
    @PatchMapping("/{id}/estado")
    public CitaResponse cambiarEstado(@PathVariable Integer id, @Valid @RequestBody CambioEstadoCitaRequest req) {
        return service.cambiarEstado(id, req);
    }

    @Operation(summary = "Eliminar cita (solo ADMIN; normalmente se cancela)")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
