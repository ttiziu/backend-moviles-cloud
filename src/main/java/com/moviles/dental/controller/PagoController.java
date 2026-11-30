package com.moviles.dental.controller;

import com.moviles.dental.dto.PagoRequest;
import com.moviles.dental.dto.PagoResponse;
import com.moviles.dental.dto.ReciboUrlResponse;
import com.moviles.dental.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {
    private final PagoService service;

    public PagoController(PagoService service) {
        this.service = service;
    }

    @GetMapping
    public List<PagoResponse> listar(@RequestParam(required = false) Integer citaId) {
        return service.listar(citaId);
    }

    @GetMapping("/{id}")
    public PagoResponse obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PagoResponse crear(@Valid @RequestBody PagoRequest req) {
        return service.crear(req);
    }

    /** Sube el recibo (PDF, JPG o PNG, max 10 MB) a Cloudflare R2. */
    @PostMapping(value = "/{id}/recibo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PagoResponse subirRecibo(@PathVariable Integer id, @RequestPart("archivo") MultipartFile archivo) {
        return service.subirRecibo(id, archivo);
    }

    /** Devuelve una URL temporal (15 min) para ver o descargar el recibo. */
    @GetMapping("/{id}/recibo")
    public ReciboUrlResponse urlRecibo(@PathVariable Integer id) {
        return service.urlRecibo(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
