package com.moviles.dental.service;

import com.moviles.dental.dto.UsuarioRequest;
import com.moviles.dental.dto.UsuarioResponse;
import com.moviles.dental.entity.Usuario;
import com.moviles.dental.exception.Errores;
import com.moviles.dental.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UsuarioService {
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public List<UsuarioResponse> listar() {
        return repo.findAll().stream().map(UsuarioResponse::from).toList();
    }

    public UsuarioResponse obtener(Integer id) {
        return UsuarioResponse.from(buscar(id));
    }

    public UsuarioResponse crear(UsuarioRequest req) {
        if (req.password() == null || req.password().isBlank()) {
            throw Errores.invalido("password es obligatorio");
        }
        return UsuarioResponse.from(repo.save(aplicar(new Usuario(), req)));
    }

    public UsuarioResponse actualizar(Integer id, UsuarioRequest req) {
        return UsuarioResponse.from(aplicar(buscar(id), req));
    }

    public void eliminar(Integer id) {
        repo.delete(buscar(id));
    }

    Usuario buscar(Integer id) {
        return repo.findById(id).orElseThrow(() -> Errores.noEncontrado("Usuario", id));
    }

    private Usuario aplicar(Usuario u, UsuarioRequest req) {
        u.setNombre(req.nombre());
        u.setCorreo(req.correo().toLowerCase());
        u.setRol(req.rol());
        if (req.password() != null && !req.password().isBlank()) {
            u.setPasswordHash(encoder.encode(req.password()));
        }
        return u;
    }
}
