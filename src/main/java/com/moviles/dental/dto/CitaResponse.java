package com.moviles.dental.dto;

import com.moviles.dental.entity.Cita;
import com.moviles.dental.entity.EstadoCita;

import java.time.LocalDate;
import java.time.LocalTime;

public record CitaResponse(Integer id,
                           Integer pacienteId, String paciente,
                           Integer odontologoId, String odontologo,
                           Integer consultorioId, String consultorio,
                           LocalDate fecha, LocalTime horaInicio, LocalTime horaFin,
                           EstadoCita estado, String motivoCancelacion) {
    public static CitaResponse from(Cita c) {
        var p = c.getPaciente();
        return new CitaResponse(c.getId(),
                p.getId(), p.getNombres() + " " + p.getApellidos(),
                c.getOdontologo().getId(), c.getOdontologo().getUsuario().getNombre(),
                c.getConsultorio().getId(), c.getConsultorio().getNombre(),
                c.getFecha(), c.getHoraInicio(), c.getHoraFin(),
                c.getEstado(), c.getMotivoCancelacion());
    }
}
