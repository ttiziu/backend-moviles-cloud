package com.moviles.dental.service;

import com.moviles.dental.dto.ConsultorioRequest;
import com.moviles.dental.dto.ConsultorioResponse;
import com.moviles.dental.entity.Consultorio;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.ConsultorioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ConsultorioService {
    private final ConsultorioRepository repo;

    public ConsultorioService(ConsultorioRepository repo) {
        this.repo = repo;
    }

    public List<ConsultorioResponse> listar() {
        return repo.findAll().stream().map(ConsultorioResponse::from).toList();
    }

    public ConsultorioResponse obtener(Integer id) {
        return ConsultorioResponse.from(buscar(id));
    }

    public ConsultorioResponse crear(ConsultorioRequest req) {
        var c = new Consultorio();
        c.setNombre(req.nombre());
        return ConsultorioResponse.from(repo.save(c));
    }

    public ConsultorioResponse actualizar(Integer id, ConsultorioRequest req) {
        var c = buscar(id);
        c.setNombre(req.nombre());
        return ConsultorioResponse.from(c);
    }

    public void eliminar(Integer id) {
        repo.delete(buscar(id));
    }

    Consultorio buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Consultorio", id));
    }
}
