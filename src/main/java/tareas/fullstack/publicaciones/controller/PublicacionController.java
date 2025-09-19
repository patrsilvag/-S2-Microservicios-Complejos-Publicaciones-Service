package tareas.fullstack.publicaciones.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.publicaciones.dto.PublicacionDTO;
import tareas.fullstack.publicaciones.dto.CreatePublicacionDTO;
import tareas.fullstack.publicaciones.dto.UpdatePublicacionDTO;
import tareas.fullstack.publicaciones.service.PublicacionService;
//import java.util.List;

@RestController
@RequestMapping("/publicaciones")
public class PublicacionController {
    
    @GetMapping
    public java.util.List<PublicacionDTO> list() {
        return service.list();
    }
private final PublicacionService service;

    public PublicacionController(PublicacionService service) {
        this.service = service;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PublicacionDTO create(@RequestBody @Valid CreatePublicacionDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PublicacionDTO update(@PathVariable Long id, @RequestBody @Valid UpdatePublicacionDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public PublicacionDTO delete(@PathVariable Long id) {
        return service.delete(id);
    }
}