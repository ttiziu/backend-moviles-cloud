package com.moviles.dental.dto;

import com.moviles.dental.entity.MetodoPago;
import com.moviles.dental.entity.Pago;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagoResponse(Integer id, Integer citaId, Integer servicioId, String servicio,
                           BigDecimal monto, MetodoPago metodo, LocalDateTime fecha,
                           String numeroRecibo, boolean tieneRecibo) {
    public static PagoResponse from(Pago p) {
        return new PagoResponse(p.getId(), p.getCita().getId(), p.getServicio().getId(),
                p.getServicio().getNombre(), p.getMonto(), p.getMetodo(), p.getFecha(),
                p.getNumeroRecibo(), p.getUrlReciboS3() != null);
    }
}
