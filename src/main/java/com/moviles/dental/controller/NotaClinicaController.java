package com.moviles.dental.controller;

import com.moviles.dental.dto.NotaClinicaRequest;
import com.moviles.dental.dto.NotaClinicaResponse;
import com.moviles.dental.service.NotaClinicaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@PreAuthorize("hasAnyRole('ADMIN', 'ODONTOLOGO')")
@RestController
@RequestMapping("/api/notas-clinicas")
public class NotaClinicaController {
    private final NotaClinicaService service;

    public NotaClinicaController(NotaClinicaService service) {
        this.service = service;
    }

    @GetMapping
    public List<NotaClinicaResponse> listarPorPaciente(@RequestParam Integer pacienteId) {
        return service.listarPorPaciente(pacienteId);
    }

    @GetMapping("/{id}")
    public NotaClinicaResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotaClinicaResponse crear(@Valid @RequestBody NotaClinicaRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public NotaClinicaResponse actualizar(@PathVariable Integer id, @Valid @RequestBody NotaClinicaRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
