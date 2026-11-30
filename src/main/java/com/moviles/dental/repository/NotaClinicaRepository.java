package com.moviles.dental.repository;

import com.moviles.dental.entity.NotaClinica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotaClinicaRepository extends JpaRepository<NotaClinica, Integer> {
    List<NotaClinica> findByPacienteIdOrderByFechaDesc(Integer pacienteId);
}
