package com.moviles.dental.controller;

import com.moviles.dental.dto.CambioEstadoCitaRequest;
import com.moviles.dental.dto.CitaRequest;
import com.moviles.dental.dto.CitaResponse;
import com.moviles.dental.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {
    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @GetMapping
    public List<CitaResponse> listar(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                                     @RequestParam(required = false) Integer odontologoId,
                                     @RequestParam(required = false) Integer pacienteId) {
        return service.listar(fecha, odontologoId, pacienteId);
    }

    @GetMapping("/{id}")
    public CitaResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CitaResponse crear(@Valid @RequestBody CitaRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public CitaResponse actualizar(@PathVariable Integer id, @Valid @RequestBody CitaRequest req) {
        return service.actualizar(id, req);
    }

    /** Confirmar, marcar atendida o cancelar (con motivo). */
    @PatchMapping("/{id}/estado")
    public CitaResponse cambiarEstado(@PathVariable Integer id, @Valid @RequestBody CambioEstadoCitaRequest req) {
        return service.cambiarEstado(id, req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
