package ec.rmdetalles.materiales.repository;
import ec.rmdetalles.materiales.domain.MovimientoMaterial; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.UUID;
public interface MovimientoMaterialRepository extends JpaRepository<MovimientoMaterial,UUID> { List<MovimientoMaterial> findByNegocioIdAndMaterialIdOrderByCreadoEnDesc(UUID negocioId,UUID materialId); }
