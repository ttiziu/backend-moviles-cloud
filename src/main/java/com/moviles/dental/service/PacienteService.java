package com.moviles.dental.service;

import com.moviles.dental.dto.PacienteRequest;
import com.moviles.dental.dto.PacienteResponse;
import com.moviles.dental.entity.Paciente;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PacienteService {
    private final PacienteRepository repo;

    public PacienteService(PacienteRepository repo) {
        this.repo = repo;
    }

    public List<PacienteResponse> listar() {
        return repo.findAll().stream().map(PacienteResponse::from).toList();
    }

    public PacienteResponse obtener(Integer id) {
        return PacienteResponse.from(buscar(id));
    }

    public PacienteResponse crear(PacienteRequest req) {
        return PacienteResponse.from(repo.save(aplicar(new Paciente(), req)));
    }

    public PacienteResponse actualizar(Integer id, PacienteRequest req) {
        return PacienteResponse.from(aplicar(buscar(id), req));
    }

    public void eliminar(Integer id) {
        repo.delete(buscar(id));
    }

    Paciente buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Paciente", id));
    }

    private Paciente aplicar(Paciente p, PacienteRequest req) {
        p.setDni(req.dni());
        p.setNombres(req.nombres());
        p.setApellidos(req.apellidos());
        p.setTelefono(req.telefono());
        p.setCorreo(req.correo());
        p.setFechaNacimiento(req.fechaNacimiento());
        return p;
    }
}
