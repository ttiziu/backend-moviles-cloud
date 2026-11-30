package com.moviles.dental.dto;

import com.moviles.dental.entity.Servicio;

import java.math.BigDecimal;

public record ServicioResponse(Integer id, String nombre, BigDecimal precio) {
    public static ServicioResponse from(Servicio s) {
        return new ServicioResponse(s.getId(), s.getNombre(), s.getPrecio());
    }
}
