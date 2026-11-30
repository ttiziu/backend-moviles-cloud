package com.moviles.dental.config;

import com.moviles.dental.entity.Rol;
import com.moviles.dental.entity.Usuario;
import com.moviles.dental.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Crea el primer ADMIN (ADMIN_CORREO / ADMIN_PASSWORD) solo si aun no hay usuarios. */
@Component
public class AdminSeeder implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(AdminSeeder.class);

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final String correo;
    private final String password;

    public AdminSeeder(UsuarioRepository usuarios, PasswordEncoder encoder,
                       @Value("${admin.correo}") String correo, @Value("${admin.password}") String password) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.correo = correo;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (usuarios.count() > 0) {
            return;
        }
        if (correo.isBlank() || password.length() < 8) {
            log.warn("No hay usuarios: define ADMIN_CORREO y ADMIN_PASSWORD (min 8 caracteres) para crear el admin");
            return;
        }
        var admin = new Usuario();
        admin.setNombre("Administrador");
        admin.setCorreo(correo.toLowerCase());
        admin.setPasswordHash(encoder.encode(password));
        admin.setRol(Rol.ADMIN);
        usuarios.save(admin);
        log.info("Usuario administrador creado: {}", admin.getCorreo());
    }
}
