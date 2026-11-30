package com.moviles.dental.dto;

import com.moviles.dental.entity.Paciente;

import java.time.LocalDate;

public record PacienteResponse(Integer id, String dni, String nombres, String apellidos,
                               String telefono, String correo, LocalDate fechaNacimiento) {
    public static PacienteResponse from(Paciente p) {
        return new PacienteResponse(p.getId(), p.getDni(), p.getNombres(), p.getApellidos(),
                p.getTelefono(), p.getCorreo(), p.getFechaNacimiento());
    }
}
