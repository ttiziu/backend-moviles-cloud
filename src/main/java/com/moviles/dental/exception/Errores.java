package com.moviles.dental.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public final class Errores {
    private Errores() {
    }

    public static ResponseStatusException noEncontrado(String recurso, Integer id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, recurso + " " + id + " no existe");
    }

    public static ResponseStatusException invalido(String mensaje) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, mensaje);
    }

    public static ResponseStatusException conflicto(String mensaje) {
        return new ResponseStatusException(HttpStatus.CONFLICT, mensaje);
    }
}
