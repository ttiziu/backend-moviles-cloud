package com.moviles.dental.repository;

import com.moviles.dental.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Integer> {
    List<Pago> findByCitaId(Integer citaId);
}
