package ec.rmdetalles.materiales.domain;
import jakarta.persistence.*; import java.util.UUID;
@Entity @Table(name="tipos_movimiento_material",schema="rm_detalles") @IdClass(TipoMovimientoMaterialId.class)
public class TipoMovimientoMaterial {
    @Id @Column(name="negocio_id",nullable=false) private UUID negocioId;
    @Id @Column(nullable=false,length=20) private String codigo;
    @Column(nullable=false,length=80) private String nombre;
    @Column(name="factor_stock",nullable=false) private short factorStock;
    @Column(nullable=false) private boolean activo;
    protected TipoMovimientoMaterial(){}
    public String getCodigo(){return codigo;}
    public String getNombre(){return nombre;}
    public short getFactorStock(){return factorStock;}
}
