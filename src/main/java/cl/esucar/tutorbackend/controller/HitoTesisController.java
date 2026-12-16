package cl.esucar.tutorbackend.controller;

import cl.esucar.tutorbackend.model.HitoTesisEntity;
import cl.esucar.tutorbackend.service.HitoTesisService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hitos")
@CrossOrigin(origins = "*")
public class HitoTesisController {

    private final HitoTesisService service;

    public HitoTesisController(HitoTesisService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<HitoTesisEntity>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HitoTesisEntity> obtenerPorId(@PathVariable String id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<HitoTesisEntity> crear(@Valid @RequestBody HitoTesisEntity hito) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(hito));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HitoTesisEntity> actualizar(@PathVariable String id, @RequestBody HitoTesisEntity hito) {
        return ResponseEntity.ok(service.actualizarOInsertar(id, hito));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}