package com.moviles.dental.dto;

import com.moviles.dental.entity.Rol;
import com.moviles.dental.entity.Usuario;

public record UsuarioResponse(Integer id, String nombre, String correo, Rol rol) {
    public static UsuarioResponse from(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getCorreo(), u.getRol());
    }
}
