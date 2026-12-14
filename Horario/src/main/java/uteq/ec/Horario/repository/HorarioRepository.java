package uteq.ec.Horario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uteq.ec.Horario.model.HorarioClase;

import java.time.LocalTime;
import java.util.List;

public interface HorarioRepository extends JpaRepository<HorarioClase, Long> {

    List<HorarioClase> findByActivoTrue();

    List<HorarioClase> findByAsignaturaContainingIgnoreCase(String asignatura);

    List<HorarioClase> findByDiaSemanaIgnoreCase(String diaSemana);

    @Query("SELECT COUNT(h) > 0 FROM HorarioClase h WHERE h.activo = true " +
            "AND UPPER(h.diaSemana) = UPPER(:diaSemana) " +
            "AND UPPER(h.aula) = UPPER(:aula) " +
            "AND (:idExcluir IS NULL OR h.id <> :idExcluir) " +
            "AND (h.horaInicio < :horaFin AND h.horaFin > :horaInicio)")
    boolean existeCruceAula(@Param("diaSemana") String diaSemana,
                            @Param("aula") String aula,
                            @Param("horaInicio") LocalTime horaInicio,
                            @Param("horaFin") LocalTime horaFin,
                            @Param("idExcluir") Long idExcluir);

    @Query("SELECT COUNT(h) > 0 FROM HorarioClase h WHERE h.activo = true " +
            "AND UPPER(h.diaSemana) = UPPER(:diaSemana) " +
            "AND UPPER(h.docente) = UPPER(:docente) " +
            "AND (:idExcluir IS NULL OR h.id <> :idExcluir) " +
            "AND (h.horaInicio < :horaFin AND h.horaFin > :horaInicio)")
    boolean existeCruceDocente(@Param("diaSemana") String diaSemana,
                               @Param("docente") String docente,
                               @Param("horaInicio") LocalTime horaInicio,
                               @Param("horaFin") LocalTime horaFin,
                               @Param("idExcluir") Long idExcluir);
}