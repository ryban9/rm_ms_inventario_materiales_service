package ec.rmdetalles.materiales.repository;
import ec.rmdetalles.materiales.domain.Material; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.Optional; import java.util.UUID;
public interface MaterialRepository extends JpaRepository<Material,UUID> {
    List<Material> findByNegocioIdOrderByNombreAsc(UUID negocioId);
    List<Material> findByNegocioIdAndActivoTrueOrderByNombreAsc(UUID negocioId);
    Optional<Material> findByIdAndNegocioId(UUID id,UUID negocioId);
    boolean existsByNegocioIdAndCodigoIgnoreCase(UUID negocioId,String codigo);
    boolean existsByNegocioIdAndCodigoIgnoreCaseAndIdNot(UUID negocioId,String codigo,UUID id);
}
