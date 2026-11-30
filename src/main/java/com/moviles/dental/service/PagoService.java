package com.moviles.dental.service;

import com.moviles.dental.dto.PagoRequest;
import com.moviles.dental.dto.PagoResponse;
import com.moviles.dental.dto.ReciboUrlResponse;
import com.moviles.dental.entity.Pago;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.PagoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class PagoService {
    private static final Map<String, String> TIPOS_RECIBO = Map.of(
            "application/pdf", "pdf", "image/jpeg", "jpg", "image/png", "png");

    private final PagoRepository repo;
    private final CitaService citas;
    private final ServicioService servicios;
    private final R2StorageService storage;

    public PagoService(PagoRepository repo, CitaService citas, ServicioService servicios, R2StorageService storage) {
        this.repo = repo;
        this.citas = citas;
        this.servicios = servicios;
        this.storage = storage;
    }

    public List<PagoResponse> listar(Integer citaId) {
        var pagos = citaId == null ? repo.findAll() : repo.findByCitaId(citaId);
        return pagos.stream().map(PagoResponse::from).toList();
    }

    public PagoResponse obtener(Integer id) {
        return PagoResponse.from(buscar(id));
    }

    public PagoResponse crear(PagoRequest req) {
        var servicio = servicios.buscar(req.servicioId());
        var p = new Pago();
        p.setCita(citas.buscar(req.citaId()));
        p.setServicio(servicio);
        p.setMonto(req.monto() != null ? req.monto() : servicio.getPrecio());
        p.setMetodo(req.metodo());
        p.setFecha(LocalDateTime.now());
        repo.save(p);
        p.setNumeroRecibo("REC-%06d".formatted(p.getId()));
        return PagoResponse.from(p);
    }

    public void eliminar(Integer id) {
        var p = buscar(id);
        repo.delete(p);
        if (p.getUrlReciboS3() != null) {
            storage.eliminar(p.getUrlReciboS3());
        }
    }

    public PagoResponse subirRecibo(Integer id, MultipartFile archivo) {
        var p = buscar(id);
        var extension = archivo == null || archivo.isEmpty() ? null : TIPOS_RECIBO.get(archivo.getContentType());
        if (extension == null) {
            throw Errores.invalido("El recibo debe ser un archivo PDF, JPG o PNG");
        }
        var clave = "recibos/%s-%s.%s".formatted(p.getNumeroRecibo(), UUID.randomUUID(), extension);
        try {
            storage.subir(clave, archivo.getContentType(), archivo.getInputStream(), archivo.getSize());
        } catch (IOException e) {
            throw Errores.invalido("No se pudo leer el archivo");
        }
        var anterior = p.getUrlReciboS3();
        p.setUrlReciboS3(clave);
        if (anterior != null) {
            storage.eliminar(anterior);
        }
        return PagoResponse.from(p);
    }

    @Transactional(readOnly = true)
    public ReciboUrlResponse urlRecibo(Integer id) {
        var p = buscar(id);
        if (p.getUrlReciboS3() == null) {
            throw Errores.noEncontrado("Recibo del pago", id);
        }
        return storage.urlFirmada(p.getUrlReciboS3());
    }

    private Pago buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Pago", id));
    }
}
