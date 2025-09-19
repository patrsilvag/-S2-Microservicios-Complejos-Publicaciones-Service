package tareas.fullstack.publicaciones.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.publicaciones.dto.CalificacionDTO;
import tareas.fullstack.publicaciones.dto.CreateCalificacionDTO;
import tareas.fullstack.publicaciones.dto.UpdateCalificacionDTO;
import tareas.fullstack.publicaciones.service.CalificacionService;

import java.util.List;

@RestController
@RequestMapping("/calificaciones")
public class CalificacionController {

    private final CalificacionService service;

    public CalificacionController(CalificacionService service) {
        this.service = service;
    }

    @GetMapping("/publicacion/{publicacionId}")
    public List<CalificacionDTO> byPublicacion(@PathVariable Long publicacionId) {
        return service.listByPublicacion(publicacionId);
    }

// GET by id removido: public CalificacionDTO get(@PathVariable Long id) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CalificacionDTO create(@RequestBody @Valid CreateCalificacionDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public CalificacionDTO update(@PathVariable Long id, @RequestBody @Valid UpdateCalificacionDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public CalificacionDTO delete(@PathVariable Long id) {
        return service.delete(id);
    }
}