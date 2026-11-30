# backend-moviles-cloud

API REST de la clinica dental (Spring Boot 4, Java 25, PostgreSQL, Cloudflare R2).

## Correr en local

1. Copia `.env.example` a `.env` y llena los valores (Postgres, `JWT_SECRET`, admin y R2).
2. `./mvnw spring-boot:run`
3. Swagger: http://localhost:8080/swagger-ui.html

Al arrancar, Flyway crea las tablas (`src/main/resources/db/migration`) y, si no hay usuarios,
se crea el admin con `ADMIN_CORREO` / `ADMIN_PASSWORD`.

En Swagger: `POST /api/auth/login` -> copia el `token` -> boton **Authorize**.

## Desplegar en Dokploy

- Application -> GitHub -> este repo, Build Type: **Dockerfile**, puerto **8080**.
- En **Environment** pon las mismas variables de `.env.example`
  (`DB_URL` con la URL interna de la base Postgres creada en Dokploy, formato `jdbc:postgresql://host:5432/db`).

## Roles

| Recurso | Lectura | Escritura |
|---|---|---|
| usuarios | ADMIN | ADMIN |
| odontologos, consultorios, servicios | todos | ADMIN |
| pacientes, citas, pagos | todos | todos (borrar citas/pagos: ADMIN) |
| notas-clinicas | ADMIN, ODONTOLOGO | ADMIN, ODONTOLOGO |

## Recibos (R2)

- `POST /api/pagos/{id}/recibo` (multipart, campo `archivo`: PDF/JPG/PNG, max 10 MB)
- `GET /api/pagos/{id}/recibo` -> URL firmada valida 15 minutos (el bucket es privado)
