package tareas.fullstack.publicaciones.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.publicaciones.dto.ComentarioDTO;
import tareas.fullstack.publicaciones.dto.CreateComentarioDTO;
import tareas.fullstack.publicaciones.dto.UpdateComentarioDTO;
import tareas.fullstack.publicaciones.service.ComentarioService;

import java.util.List;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {

    private final ComentarioService service;

    public ComentarioController(ComentarioService service) {
        this.service = service;
    }

    @GetMapping("/publicacion/{publicacionId}")
    public List<ComentarioDTO> byPublicacion(@PathVariable Long publicacionId) {
        return service.listByPublicacion(publicacionId);
    }

// GET by id removido: public ComentarioDTO get(@PathVariable Long id) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ComentarioDTO create(@RequestBody @Valid CreateComentarioDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ComentarioDTO update(@PathVariable Long id, @RequestBody @Valid UpdateComentarioDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ComentarioDTO delete(@PathVariable Long id) {
        return service.delete(id);
    }
}