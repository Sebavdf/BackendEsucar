package cl.esucar.tutorbackend.controller;

import cl.esucar.tutorbackend.model.PreguntaFaqEntity;
import cl.esucar.tutorbackend.service.PreguntaFaqService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faqs")
@CrossOrigin(origins = "*")
public class PreguntaFaqController {

    private final PreguntaFaqService service;

    public PreguntaFaqController(PreguntaFaqService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PreguntaFaqEntity>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @PostMapping
    public ResponseEntity<PreguntaFaqEntity> crear(@Valid @RequestBody PreguntaFaqEntity faq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(faq));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}