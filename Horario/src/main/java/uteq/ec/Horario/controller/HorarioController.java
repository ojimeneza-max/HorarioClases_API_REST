package uteq.ec.Horario.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uteq.ec.Horario.dto.HorarioPatchDTO;
import uteq.ec.Horario.dto.HorarioRequestDTO;
import uteq.ec.Horario.dto.HorarioResponseDTO;
import uteq.ec.Horario.service.HorarioService;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/horarios")
public class HorarioController {

    private final HorarioService horarioService;

    public HorarioController(HorarioService horarioService) {
        this.horarioService = horarioService;
    }

    @GetMapping
    public ResponseEntity<List<HorarioResponseDTO>> listarTodos() {
        return ResponseEntity.ok(horarioService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HorarioResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(horarioService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<HorarioResponseDTO> crear(@Valid @RequestBody HorarioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(horarioService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HorarioResponseDTO> actualizarCompleto(@PathVariable Long id,
                                                                 @Valid @RequestBody HorarioRequestDTO dto) {
        return ResponseEntity.ok(horarioService.actualizarCompleto(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<HorarioResponseDTO> actualizarParcial(@PathVariable Long id,
                                                                @Valid @RequestBody HorarioPatchDTO dto) {
        return ResponseEntity.ok(horarioService.actualizarParcial(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        horarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/activos")
    public ResponseEntity<List<HorarioResponseDTO>> listarActivos() {
        return ResponseEntity.ok(horarioService.listarActivos());
    }

    @GetMapping("/total")
    public ResponseEntity contarTotal() {
        return ResponseEntity.ok(Collections.singletonMap("total", horarioService.contarTotal()));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<HorarioResponseDTO>> buscarPorAsignatura(@RequestParam String valor) {
        return ResponseEntity.ok(horarioService.buscarPorAsignatura(valor));
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<HorarioResponseDTO>> filtrarPorDia(@RequestParam String criterio) {
        return ResponseEntity.ok(horarioService.filtrarPorDia(criterio));
    }
}