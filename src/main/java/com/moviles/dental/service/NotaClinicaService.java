package com.moviles.dental.service;

import com.moviles.dental.dto.NotaClinicaRequest;
import com.moviles.dental.dto.NotaClinicaResponse;
import com.moviles.dental.entity.NotaClinica;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.NotaClinicaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class NotaClinicaService {
    private final NotaClinicaRepository repo;
    private final CitaService citas;

    public NotaClinicaService(NotaClinicaRepository repo, CitaService citas) {
        this.repo = repo;
        this.citas = citas;
    }

    public List<NotaClinicaResponse> listarPorPaciente(Integer pacienteId) {
        return repo.findByPacienteIdOrderByFechaDesc(pacienteId).stream().map(NotaClinicaResponse::from).toList();
    }

    public NotaClinicaResponse obtener(Integer id) {
        return NotaClinicaResponse.from(buscar(id));
    }

    public NotaClinicaResponse crear(NotaClinicaRequest req) {
        var n = new NotaClinica();
        n.setFecha(LocalDateTime.now());
        return NotaClinicaResponse.from(repo.save(aplicar(n, req)));
    }

    public NotaClinicaResponse actualizar(Integer id, NotaClinicaRequest req) {
        return NotaClinicaResponse.from(aplicar(buscar(id), req));
    }

    public void eliminar(Integer id) {
        repo.delete(buscar(id));
    }

    private NotaClinica buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Nota clinica", id));
    }

    private NotaClinica aplicar(NotaClinica n, NotaClinicaRequest req) {
        var cita = citas.buscar(req.citaId());
        n.setCita(cita);
        n.setPaciente(cita.getPaciente());
        n.setOdontologo(cita.getOdontologo());
        n.setDiagnostico(req.diagnostico());
        n.setProcedimiento(req.procedimiento());
        n.setObservaciones(req.observaciones());
        return n;
    }
}
