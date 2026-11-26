package ec.rmdetalles.materiales.repository;
import ec.rmdetalles.materiales.domain.*; import jakarta.persistence.LockModeType; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.Optional; import java.util.UUID;
public interface InventarioMaterialRepository extends JpaRepository<InventarioMaterial,InventarioMaterialId> {
    Optional<InventarioMaterial> findByNegocioIdAndMaterialId(UUID negocioId,UUID materialId);
    @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select i from InventarioMaterial i where i.negocioId=:n and i.materialId=:m") Optional<InventarioMaterial> bloquear(@Param("n") UUID negocioId,@Param("m") UUID materialId);
    @Modifying @Query(value="INSERT INTO rm_detalles.inventario_materiales (negocio_id,material_id,stock_actual) VALUES (:n,:m,0) ON CONFLICT (negocio_id,material_id) DO NOTHING",nativeQuery=true) void crearFilaSiFalta(@Param("n") UUID negocioId,@Param("m") UUID materialId);
}
