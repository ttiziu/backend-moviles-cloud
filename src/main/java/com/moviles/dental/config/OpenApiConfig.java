package com.moviles.dental.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(title = "API Clinica Dental", version = "1.0", description = """
                **Como probar**
                1. `POST /api/auth/login` con el admin (ADMIN_CORREO / ADMIN_PASSWORD) y copia el `token`.
                2. Boton **Authorize** (candado) y pega el token.
                3. Ya hay datos de prueba (odontologa Ana Torres, 2 pacientes, 2 citas, 1 nota, 1 pago con recibo).
                   Los ejemplos de cada POST crean registros nuevos que encajan con esos datos,
                   en este orden: usuario -> odontologo -> consultorio -> servicio -> paciente -> cita -> pago -> recibo.

                Errores: 400 datos invalidos, 401 sin token, 403 sin permiso por rol, 404 no existe, 409 duplicado o cruce de horario.
                """),
        security = @SecurityRequirement(name = "bearer"))
@SecurityScheme(name = "bearer", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")
public class OpenApiConfig {
}
