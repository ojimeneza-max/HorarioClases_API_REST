package uteq.ec.Horario.dto;

import jakarta.validation.constraints.*;
import java.time.LocalTime;

public class HorarioRequestDTO {

    @NotBlank(message = "La asignatura es obligatoria")
    @Size(min = 3, max = 100, message = "La asignatura debe tener entre 3 y 100 caracteres")
    private String asignatura;

    @NotBlank(message = "El docente es obligatorio")
    @Size(min = 5, max = 100, message = "El nombre del docente debe tener entre 5 y 100 caracteres")
    private String docente;

    @NotBlank(message = "El día de la semana es obligatorio")
    @Pattern(regexp = "^(LUNES|MARTES|MIERCOLES|JUEVES|VIERNES|SABADO)$",
            message = "El día debe ser LUNES, MARTES, MIERCOLES, JUEVES, VIERNES o SABADO")
    private String diaSemana;

    @NotNull(message = "La hora de inicio es obligatoria")
    private LocalTime horaInicio;

    @NotNull(message = "La hora de fin es obligatoria")
    private LocalTime horaFin;

    @NotBlank(message = "El aula es obligatoria")
    @Size(min = 2, max = 30, message = "El aula debe tener entre 2 y 30 caracteres")
    private String aula;

    @NotNull(message = "El cupo máximo es obligatorio")
    @Min(value = 5, message = "El cupo mínimo permitido es 5")
    @Max(value = 60, message = "El cupo máximo permitido es 60")
    private Integer cupoMaximo;

    @NotNull(message = "El estado activo es obligatorio")
    private Boolean activo;

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public String getDocente() { return docente; }
    public void setDocente(String docente) { this.docente = docente; }

    public String getDiaSemana() { return diaSemana; }
    public void setDiaSemana(String diaSemana) { this.diaSemana = diaSemana; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    public String getAula() { return aula; }
    public void setAula(String aula) { this.aula = aula; }

    public Integer getCupoMaximo() { return cupoMaximo; }
    public void setCupoMaximo(Integer cupoMaximo) { this.cupoMaximo = cupoMaximo; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}