package com.moviles.dental.controller;

import com.moviles.dental.dto.PagoRequest;
import com.moviles.dental.dto.PagoResponse;
import com.moviles.dental.dto.ReciboUrlResponse;
import com.moviles.dental.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Tag(name = "9. Pagos", description = "Cobros por cita y recibos en Cloudflare R2")
@RestController
@RequestMapping("/api/pagos")
public class PagoController {
    private final PagoService service;

    public PagoController(PagoService service) {
        this.service = service;
    }

    @Operation(summary = "Listar pagos (filtro opcional: citaId)")
    @GetMapping
    public List<PagoResponse> listar(@RequestParam(required = false) Integer citaId) {
        return service.listar(citaId);
    }

    @Operation(summary = "Obtener pago por id")
    @GetMapping("/{id}")
    public PagoResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @Operation(summary = "Registrar pago (genera numeroRecibo)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PagoResponse crear(@Valid @RequestBody PagoRequest req) {
        return service.crear(req);
    }

    @Operation(summary = "Subir recibo PDF/JPG/PNG a R2 (max 10 MB)")
    @PostMapping(value = "/{id}/recibo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PagoResponse subirRecibo(@PathVariable Integer id, @RequestPart("archivo") MultipartFile archivo) {
        return service.subirRecibo(id, archivo);
    }

    @Operation(summary = "Obtener URL temporal (15 min) del recibo")
    @GetMapping("/{id}/recibo")
    public ReciboUrlResponse urlRecibo(@PathVariable Integer id) {
        return service.urlRecibo(id);
    }

    @Operation(summary = "Eliminar pago (solo ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
