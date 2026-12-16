package cl.esucar.tutorbackend.service;

import cl.esucar.tutorbackend.exception.ResourceNotFoundException;
import cl.esucar.tutorbackend.model.PreguntaFaqEntity;
import cl.esucar.tutorbackend.repository.PreguntaFaqRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PreguntaFaqService {

    private final PreguntaFaqRepository preguntaFaqRepository;

    public PreguntaFaqService(PreguntaFaqRepository preguntaFaqRepository) {
        this.preguntaFaqRepository = preguntaFaqRepository;
    }

    @Transactional(readOnly = true)
    public List<PreguntaFaqEntity> listarTodas() {
        return preguntaFaqRepository.findAll();
    }

    @Transactional(readOnly = true)
    public PreguntaFaqEntity obtenerPorId(String id) {
        return preguntaFaqRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la pregunta FAQ con ID: " + id));
    }

    @Transactional
    public PreguntaFaqEntity crear(PreguntaFaqEntity faq) {
        if (faq.getId() == null || faq.getId().isBlank()) {
            faq.setId(UUID.randomUUID().toString());
        } else {
            faq.setId(faq.getId().trim());
        }
        return preguntaFaqRepository.save(faq);
    }

    @Transactional
    public void eliminar(String id) {
        if (!preguntaFaqRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se encontro la pregunta FAQ con ID: " + id);
        }
        preguntaFaqRepository.deleteById(id);
    }
}
