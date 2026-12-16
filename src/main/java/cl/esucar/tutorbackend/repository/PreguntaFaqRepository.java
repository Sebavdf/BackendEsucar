package cl.esucar.tutorbackend.repository;

import cl.esucar.tutorbackend.model.PreguntaFaqEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PreguntaFaqRepository extends JpaRepository<PreguntaFaqEntity, String> {

    List<PreguntaFaqEntity> findByCategoriaIgnoreCase(String categoria);
}
