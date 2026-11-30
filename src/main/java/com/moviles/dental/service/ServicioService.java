package com.moviles.dental.service;

import com.moviles.dental.dto.ServicioRequest;
import com.moviles.dental.dto.ServicioResponse;
import com.moviles.dental.entity.Servicio;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.ServicioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ServicioService {
    private final ServicioRepository repo;

    public ServicioService(ServicioRepository repo) {
        this.repo = repo;
    }

    public List<ServicioResponse> listar() {
        return repo.findAll().stream().map(ServicioResponse::from).toList();
    }

    public ServicioResponse obtener(Integer id) {
        return ServicioResponse.from(buscar(id));
    }

    public ServicioResponse crear(ServicioRequest req) {
        var s = new Servicio();
        s.setNombre(req.nombre());
        s.setPrecio(req.precio());
        return ServicioResponse.from(repo.save(s));
    }

    public ServicioResponse actualizar(Integer id, ServicioRequest req) {
        var s = buscar(id);
        s.setNombre(req.nombre());
        s.setPrecio(req.precio());
        return ServicioResponse.from(s);
    }

    public void eliminar(Integer id) {
        repo.delete(buscar(id));
    }

    Servicio buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Servicio", id));
    }
}
