package ec.rmdetalles.materiales.domain;
import jakarta.persistence.*; import org.hibernate.annotations.UpdateTimestamp; import java.math.BigDecimal; import java.time.OffsetDateTime; import java.util.UUID;
@Entity @Table(name="inventario_materiales",schema="rm_detalles") @IdClass(InventarioMaterialId.class)
public class InventarioMaterial {
    @Id @Column(name="negocio_id",nullable=false) private UUID negocioId;
    @Id @Column(name="material_id",nullable=false) private UUID materialId;
    @Column(name="stock_actual",nullable=false,precision=12,scale=3) private BigDecimal stockActual;
    @UpdateTimestamp @Column(name="actualizado_en",nullable=false) private OffsetDateTime actualizadoEn;
    protected InventarioMaterial(){} public BigDecimal getStockActual(){return stockActual;} public OffsetDateTime getActualizadoEn(){return actualizadoEn;}
    public void aplicarCambio(BigDecimal variacion){this.stockActual=stockActual.add(variacion);}
}
