package uteq.ec.Horario.service;

import org.springframework.stereotype.Service;
import uteq.ec.Horario.component.CodigoHorarioGenerator;
import uteq.ec.Horario.dto.HorarioPatchDTO;
import uteq.ec.Horario.dto.HorarioRequestDTO;
import uteq.ec.Horario.dto.HorarioResponseDTO;
import uteq.ec.Horario.error.BusinessConflictException;
import uteq.ec.Horario.error.ResourceNotFoundException;
import uteq.ec.Horario.model.HorarioClase;
import uteq.ec.Horario.repository.HorarioRepository;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HorarioService {

    private final HorarioRepository horarioRepository;
    private final CodigoHorarioGenerator codigoGenerator;

    public HorarioService(HorarioRepository horarioRepository, CodigoHorarioGenerator codigoGenerator) {
        this.horarioRepository = horarioRepository;
        this.codigoGenerator = codigoGenerator;
    }

    public List<HorarioResponseDTO> listarTodos() {
        return horarioRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public HorarioResponseDTO buscarPorId(Long id) {
        HorarioClase horario = horarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un horario con ID: " + id));
        return toDTO(horario);
    }

    public HorarioResponseDTO crear(HorarioRequestDTO dto) {
        validarReglasNegocio(dto.getDiaSemana(), dto.getAula(), dto.getDocente(),
                dto.getHoraInicio(), dto.getHoraFin(), dto.getActivo(), null);

        HorarioClase entidad = new HorarioClase();
        entidad.setCodigoHorario(codigoGenerator.generarSiguienteCodigo());
        copiarDatos(dto, entidad);

        return toDTO(horarioRepository.save(entidad));
    }

    public HorarioResponseDTO actualizarCompleto(Long id, HorarioRequestDTO dto) {
        HorarioClase existente = horarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un horario con ID: " + id));

        validarReglasNegocio(dto.getDiaSemana(), dto.getAula(), dto.getDocente(),
                dto.getHoraInicio(), dto.getHoraFin(), dto.getActivo(), id);

        copiarDatos(dto, existente);
        return toDTO(horarioRepository.save(existente));
    }

    public HorarioResponseDTO actualizarParcial(Long id, HorarioPatchDTO dto) {
        HorarioClase existente = horarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un horario con ID: " + id));

        if (dto.getAsignatura() != null) existente.setAsignatura(dto.getAsignatura().trim());
        if (dto.getDocente() != null) existente.setDocente(dto.getDocente().trim());
        if (dto.getDiaSemana() != null) existente.setDiaSemana(dto.getDiaSemana().toUpperCase());
        if (dto.getHoraInicio() != null) existente.setHoraInicio(dto.getHoraInicio());
        if (dto.getHoraFin() != null) existente.setHoraFin(dto.getHoraFin());
        if (dto.getAula() != null) existente.setAula(dto.getAula().toUpperCase().trim());
        if (dto.getCupoMaximo() != null) existente.setCupoMaximo(dto.getCupoMaximo());
        if (dto.getActivo() != null) existente.setActivo(dto.getActivo());

        validarReglasNegocio(existente.getDiaSemana(), existente.getAula(), existente.getDocente(),
                existente.getHoraInicio(), existente.getHoraFin(), existente.getActivo(), id);

        return toDTO(horarioRepository.save(existente));
    }

    public void eliminar(Long id) {
        if (!horarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("No existe un horario con ID: " + id);
        }
        horarioRepository.deleteById(id);
    }

    public List<HorarioResponseDTO> listarActivos() {
        return horarioRepository.findByActivoTrue().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public long contarTotal() {
        return horarioRepository.count();
    }

    public List<HorarioResponseDTO> buscarPorAsignatura(String valor) {
        return horarioRepository.findByAsignaturaContainingIgnoreCase(valor)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<HorarioResponseDTO> filtrarPorDia(String criterio) {
        return horarioRepository.findByDiaSemanaIgnoreCase(criterio)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    private void validarReglasNegocio(String diaSemana, String aula, String docente,
                                      LocalTime horaInicio, LocalTime horaFin,
                                      Boolean activo, Long idExcluir) {
        if (!horaFin.isAfter(horaInicio)) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la hora de inicio");
        }
        long minutos = Duration.between(horaInicio, horaFin).toMinutes();
        if (minutos < 45) {
            throw new IllegalArgumentException("La duración mínima de una clase debe ser de 45 minutos");
        }

        if (Boolean.TRUE.equals(activo)) {
            if (horarioRepository.existeCruceAula(diaSemana, aula, horaInicio, horaFin, idExcluir)) {
                throw new BusinessConflictException("Conflicto de aula: el aula " + aula +
                        " ya está ocupada el día " + diaSemana + " en esa franja horaria");
            }
            if (horarioRepository.existeCruceDocente(diaSemana, docente, horaInicio, horaFin, idExcluir)) {
                throw new BusinessConflictException("Conflicto de docente: " + docente +
                        " ya tiene una clase asignada el día " + diaSemana + " en esa franja horaria");
            }
        }
    }

    private void copiarDatos(HorarioRequestDTO dto, HorarioClase entidad) {
        entidad.setAsignatura(dto.getAsignatura().trim());
        entidad.setDocente(dto.getDocente().trim());
        entidad.setDiaSemana(dto.getDiaSemana().toUpperCase());
        entidad.setHoraInicio(dto.getHoraInicio());
        entidad.setHoraFin(dto.getHoraFin());
        entidad.setAula(dto.getAula().toUpperCase().trim());
        entidad.setCupoMaximo(dto.getCupoMaximo());
        entidad.setActivo(dto.getActivo());
    }

    private HorarioResponseDTO toDTO(HorarioClase entidad) {
        HorarioResponseDTO dto = new HorarioResponseDTO();
        dto.setId(entidad.getId());
        dto.setCodigoHorario(entidad.getCodigoHorario());
        dto.setAsignatura(entidad.getAsignatura());
        dto.setDocente(entidad.getDocente());
        dto.setDiaSemana(entidad.getDiaSemana());
        dto.setHoraInicio(entidad.getHoraInicio());
        dto.setHoraFin(entidad.getHoraFin());
        dto.setAula(entidad.getAula());
        dto.setCupoMaximo(entidad.getCupoMaximo());
        dto.setActivo(entidad.getActivo());
        return dto;
    }
}