package com.moviles.dental.dto;

import com.moviles.dental.entity.NotaClinica;

import java.time.LocalDateTime;

public record NotaClinicaResponse(Integer id, Integer citaId, Integer pacienteId, Integer odontologoId,
                                  String diagnostico, String procedimiento, String observaciones,
                                  LocalDateTime fecha) {
    public static NotaClinicaResponse from(NotaClinica n) {
        return new NotaClinicaResponse(n.getId(), n.getCita().getId(), n.getPaciente().getId(),
                n.getOdontologo().getId(), n.getDiagnostico(), n.getProcedimiento(),
                n.getObservaciones(), n.getFecha());
    }
}
