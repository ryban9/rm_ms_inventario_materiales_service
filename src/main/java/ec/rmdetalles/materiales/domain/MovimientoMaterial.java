package ec.rmdetalles.materiales.domain;
import jakarta.persistence.*; import org.hibernate.annotations.CreationTimestamp; import java.math.BigDecimal; import java.time.OffsetDateTime; import java.util.UUID;
@Entity @Table(name="movimientos_materiales",schema="rm_detalles")
public class MovimientoMaterial {
    @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
    @Column(name="negocio_id",nullable=false,updatable=false) private UUID negocioId;
    @Column(name="material_id",nullable=false,updatable=false) private UUID materialId;
    @Column(name="tipo_codigo",nullable=false,length=20,updatable=false) private String tipoCodigo;
    @Column(nullable=false,precision=12,scale=3,updatable=false) private BigDecimal cantidad;
    @Column(length=240,updatable=false) private String motivo;
    @Column(name="registrado_por",updatable=false) private UUID registradoPor;
    @CreationTimestamp @Column(name="creado_en",nullable=false,updatable=false) private OffsetDateTime creadoEn;
    protected MovimientoMaterial(){}
    public MovimientoMaterial(UUID negocioId,UUID materialId,String tipoCodigo,BigDecimal cantidad,String motivo,UUID registradoPor){this.negocioId=negocioId;this.materialId=materialId;this.tipoCodigo=tipoCodigo;this.cantidad=cantidad;this.motivo=motivo;this.registradoPor=registradoPor;}
    public UUID getId(){return id;} public UUID getMaterialId(){return materialId;} public String getTipoCodigo(){return tipoCodigo;} public BigDecimal getCantidad(){return cantidad;} public String getMotivo(){return motivo;} public UUID getRegistradoPor(){return registradoPor;} public OffsetDateTime getCreadoEn(){return creadoEn;}
}
