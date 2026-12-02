package ec.rmdetalles.materiales.repository;
import ec.rmdetalles.materiales.domain.TipoMovimientoMaterial; import ec.rmdetalles.materiales.domain.TipoMovimientoMaterialId; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional; import java.util.UUID;
public interface TipoMovimientoMaterialRepository extends JpaRepository<TipoMovimientoMaterial,TipoMovimientoMaterialId> {
    Optional<TipoMovimientoMaterial> findByNegocioIdAndCodigoAndActivoTrue(UUID negocioId,String codigo);
    java.util.List<TipoMovimientoMaterial> findByNegocioIdAndActivoTrueOrderByNombreAsc(UUID negocioId);
}
