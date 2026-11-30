package com.moviles.dental.repository;

import com.moviles.dental.entity.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Integer> {

    @Query("""
            select c from Cita c
            where (cast(:fecha as LocalDate) is null or c.fecha = :fecha)
              and (cast(:odontologoId as Integer) is null or c.odontologo.id = :odontologoId)
              and (cast(:pacienteId as Integer) is null or c.paciente.id = :pacienteId)
            order by c.fecha, c.horaInicio""")
    List<Cita> buscar(@Param("fecha") LocalDate fecha,
                      @Param("odontologoId") Integer odontologoId,
                      @Param("pacienteId") Integer pacienteId);

    /** Hay cruce si otra cita activa del mismo odontologo o consultorio se solapa en horario. */
    @Query("""
            select count(c) > 0 from Cita c
            where c.fecha = :fecha
              and c.estado <> com.moviles.dental.entity.EstadoCita.CANCELADA
              and c.horaInicio < :fin and c.horaFin > :inicio
              and (c.odontologo.id = :odontologoId or c.consultorio.id = :consultorioId)
              and (cast(:excluirId as Integer) is null or c.id <> :excluirId)""")
    boolean existeCruce(@Param("fecha") LocalDate fecha,
                        @Param("inicio") LocalTime inicio,
                        @Param("fin") LocalTime fin,
                        @Param("odontologoId") Integer odontologoId,
                        @Param("consultorioId") Integer consultorioId,
                        @Param("excluirId") Integer excluirId);
}
