package com.moviles.dental.dto;

import com.moviles.dental.entity.Odontologo;

public record OdontologoResponse(Integer id, Integer usuarioId, String nombre, String especialidad, String colegiatura) {
    public static OdontologoResponse from(Odontologo o) {
        return new OdontologoResponse(o.getId(), o.getUsuario().getId(), o.getUsuario().getNombre(),
                o.getEspecialidad(), o.getColegiatura());
    }
}
