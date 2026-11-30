package com.moviles.dental.dto;

import com.moviles.dental.entity.Consultorio;

public record ConsultorioResponse(Integer id, String nombre) {
    public static ConsultorioResponse from(Consultorio c) {
        return new ConsultorioResponse(c.getId(), c.getNombre());
    }
}
