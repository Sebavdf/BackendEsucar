package cl.esucar.tutorbackend.repository;

import cl.esucar.tutorbackend.model.HitoTesisEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HitoTesisRepository extends JpaRepository<HitoTesisEntity, String> {

    List<HitoTesisEntity> findAllByOrderByFechaLimiteAsc();

    List<HitoTesisEntity> findByEtapaIgnoreCase(String etapa);

    List<HitoTesisEntity> findByEstadoIgnoreCase(String estado);
}
