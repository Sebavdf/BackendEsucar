package cl.esucar.tutorbackend.service;

import cl.esucar.tutorbackend.exception.ResourceNotFoundException;
import cl.esucar.tutorbackend.model.HitoTesisEntity;
import cl.esucar.tutorbackend.repository.HitoTesisRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HitoTesisService {

    private final HitoTesisRepository hitoTesisRepository;
    private final Validator validator;

    public HitoTesisService(HitoTesisRepository hitoTesisRepository, Validator validator) {
        this.hitoTesisRepository = hitoTesisRepository;
        this.validator = validator;
    }

    @Transactional(readOnly = true)
    public List<HitoTesisEntity> listarTodos() {
        return hitoTesisRepository.findAllByOrderByFechaLimiteAsc();
    }

    @Transactional(readOnly = true)
    public HitoTesisEntity obtenerPorId(String id) {
        return hitoTesisRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el hito de tesis con ID: " + id));
    }

    @Transactional
    public HitoTesisEntity crear(HitoTesisEntity hito) {
        if (hito.getId() == null || hito.getId().isBlank()) {
            hito.setId(UUID.randomUUID().toString());
        } else {
            hito.setId(hito.getId().trim());
        }

        if (hito.getEstado() == null || hito.getEstado().isBlank()) {
            hito.setEstado("POR_INICIAR");
        }

        return hitoTesisRepository.save(hito);
    }

    @Transactional
    public HitoTesisEntity actualizarOInsertar(String id, HitoTesisEntity datos) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID del hito en la ruta no puede estar vacio");
        }

        String idNormalizado = id.trim();
        Optional<HitoTesisEntity> existenteOpt = hitoTesisRepository.findById(idNormalizado);

        HitoTesisEntity entidadObjetivo;
        if (existenteOpt.isPresent()) {
            entidadObjetivo = existenteOpt.get();
            aplicarActualizacionParcialOCompleta(entidadObjetivo, datos);
        } else {
            // Upsert para soportar sincronizacion de IDs generados en modo offline desde la app movil
            entidadObjetivo = new HitoTesisEntity();
            entidadObjetivo.setId(idNormalizado);
            entidadObjetivo.setTitulo(datos.getTitulo());
            entidadObjetivo.setDescripcion(datos.getDescripcion());
            entidadObjetivo.setEtapa(datos.getEtapa());
            entidadObjetivo.setEstado(
                    datos.getEstado() == null || datos.getEstado().isBlank() ? "POR_INICIAR" : datos.getEstado());
            entidadObjetivo.setFechaLimite(datos.getFechaLimite());
            entidadObjetivo.setEnlaceDrive(datos.getEnlaceDrive());
            entidadObjetivo.setObservacionDocente(datos.getObservacionDocente());
            entidadObjetivo.setRutaEvidenciaFoto(datos.getRutaEvidenciaFoto());
        }

        validarEntidad(entidadObjetivo);
        return hitoTesisRepository.save(entidadObjetivo);
    }

    @Transactional
    public void eliminar(String id) {
        if (!hitoTesisRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se encontro el hito de tesis con ID: " + id);
        }
        hitoTesisRepository.deleteById(id);
    }

    private void aplicarActualizacionParcialOCompleta(HitoTesisEntity destino, HitoTesisEntity origen) {
        if (origen.getTitulo() != null) {
            destino.setTitulo(origen.getTitulo());
        }
        if (origen.getDescripcion() != null) {
            destino.setDescripcion(origen.getDescripcion());
        }
        if (origen.getEtapa() != null) {
            destino.setEtapa(origen.getEtapa());
        }
        if (origen.getEstado() != null) {
            destino.setEstado(origen.getEstado());
        }
        if (origen.getFechaLimite() != null) {
            destino.setFechaLimite(origen.getFechaLimite());
        }
        if (origen.getEnlaceDrive() != null) {
            destino.setEnlaceDrive(origen.getEnlaceDrive());
        }
        if (origen.getObservacionDocente() != null) {
            destino.setObservacionDocente(origen.getObservacionDocente());
        }
        if (origen.getRutaEvidenciaFoto() != null) {
            destino.setRutaEvidenciaFoto(origen.getRutaEvidenciaFoto());
        }
    }

    private void validarEntidad(HitoTesisEntity hito) {
        Set<ConstraintViolation<HitoTesisEntity>> violaciones = validator.validate(hito);
        if (!violaciones.isEmpty()) {
            throw new ConstraintViolationException(violaciones);
        }
    }
}
