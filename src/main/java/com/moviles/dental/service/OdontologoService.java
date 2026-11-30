package com.moviles.dental.service;

import com.moviles.dental.dto.OdontologoRequest;
import com.moviles.dental.dto.OdontologoResponse;
import com.moviles.dental.entity.Odontologo;
import com.moviles.dental.entity.Rol;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.OdontologoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OdontologoService {
    private final OdontologoRepository repo;
    private final UsuarioService usuarios;

    public OdontologoService(OdontologoRepository repo, UsuarioService usuarios) {
        this.repo = repo;
        this.usuarios = usuarios;
    }

    public List<OdontologoResponse> listar() {
        return repo.findAll().stream().map(OdontologoResponse::from).toList();
    }

    public OdontologoResponse obtener(Integer id) {
        return OdontologoResponse.from(buscar(id));
    }

    public OdontologoResponse crear(OdontologoRequest req) {
        return OdontologoResponse.from(repo.save(aplicar(new Odontologo(), req)));
    }

    public OdontologoResponse actualizar(Integer id, OdontologoRequest req) {
        return OdontologoResponse.from(aplicar(buscar(id), req));
    }

    public void eliminar(Integer id) {
        repo.delete(buscar(id));
    }

    Odontologo buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Odontologo", id));
    }

    private Odontologo aplicar(Odontologo o, OdontologoRequest req) {
        var usuario = usuarios.buscar(req.usuarioId());
        if (usuario.getRol() != Rol.ODONTOLOGO) {
            throw Errores.invalido("El usuario " + usuario.getId() + " no tiene rol ODONTOLOGO");
        }
        o.setUsuario(usuario);
        o.setEspecialidad(req.especialidad());
        o.setColegiatura(req.colegiatura());
        return o;
    }
}
