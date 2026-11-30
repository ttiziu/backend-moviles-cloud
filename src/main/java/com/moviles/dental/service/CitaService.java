package com.moviles.dental.service;

import com.moviles.dental.dto.CambioEstadoCitaRequest;
import com.moviles.dental.dto.CitaRequest;
import com.moviles.dental.dto.CitaResponse;
import com.moviles.dental.entity.Cita;
import com.moviles.dental.entity.EstadoCita;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.CitaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class CitaService {
    private final CitaRepository repo;
    private final PacienteService pacientes;
    private final OdontologoService odontologos;
    private final ConsultorioService consultorios;

    public CitaService(CitaRepository repo, PacienteService pacientes,
                       OdontologoService odontologos, ConsultorioService consultorios) {
        this.repo = repo;
        this.pacientes = pacientes;
        this.odontologos = odontologos;
        this.consultorios = consultorios;
    }

    public List<CitaResponse> listar(LocalDate fecha, Integer odontologoId, Integer pacienteId) {
        return repo.buscar(fecha, odontologoId, pacienteId).stream().map(CitaResponse::from).toList();
    }

    public CitaResponse obtener(Integer id) {
        return CitaResponse.from(buscar(id));
    }

    public CitaResponse crear(CitaRequest req) {
        var c = new Cita();
        c.setEstado(EstadoCita.PROGRAMADA);
        return CitaResponse.from(repo.save(aplicar(c, req)));
    }

    public CitaResponse actualizar(Integer id, CitaRequest req) {
        var c = buscar(id);
        exigirAbierta(c);
        return CitaResponse.from(aplicar(c, req));
    }

    public CitaResponse cambiarEstado(Integer id, CambioEstadoCitaRequest req) {
        var c = buscar(id);
        exigirAbierta(c);
        if (req.estado() == EstadoCita.CANCELADA) {
            if (req.motivoCancelacion() == null || req.motivoCancelacion().isBlank()) {
                throw Errores.invalido("motivoCancelacion es obligatorio para cancelar");
            }
            c.setMotivoCancelacion(req.motivoCancelacion());
        }
        c.setEstado(req.estado());
        return CitaResponse.from(c);
    }

    public void eliminar(Integer id) {
        repo.delete(buscar(id));
    }

    Cita buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Cita", id));
    }

    private void exigirAbierta(Cita c) {
        if (c.getEstado() == EstadoCita.CANCELADA || c.getEstado() == EstadoCita.ATENDIDA) {
            throw Errores.conflicto("La cita esta " + c.getEstado() + " y ya no se puede modificar");
        }
    }

    private Cita aplicar(Cita c, CitaRequest req) {
        if (!req.horaFin().isAfter(req.horaInicio())) {
            throw Errores.invalido("horaFin debe ser posterior a horaInicio");
        }
        if (repo.existeCruce(req.fecha(), req.horaInicio(), req.horaFin(),
                req.odontologoId(), req.consultorioId(), c.getId())) {
            throw Errores.conflicto("El odontologo o el consultorio ya tiene una cita en ese horario");
        }
        c.setPaciente(pacientes.buscar(req.pacienteId()));
        c.setOdontologo(odontologos.buscar(req.odontologoId()));
        c.setConsultorio(consultorios.buscar(req.consultorioId()));
        c.setFecha(req.fecha());
        c.setHoraInicio(req.horaInicio());
        c.setHoraFin(req.horaFin());
        return c;
    }
}
