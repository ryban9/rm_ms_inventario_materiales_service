package ec.rmdetalles.materiales.domain;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;
import java.util.UUID;
@Entity @Table(name="materiales",schema="rm_detalles")
public class Material {
    @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
    @Column(name="negocio_id",nullable=false,updatable=false) private UUID negocioId;
    @Column(nullable=false,length=50) private String codigo;
    @Column(nullable=false,length=160) private String nombre;
    @Column(columnDefinition="text") private String descripcion;
    @Column(name="unidad_medida",nullable=false,length=20) private String unidadMedida;
    @Column(nullable=false) private boolean activo=true;
    @CreationTimestamp @Column(name="creado_en",nullable=false,updatable=false) private OffsetDateTime creadoEn;
    @UpdateTimestamp @Column(name="actualizado_en",nullable=false) private OffsetDateTime actualizadoEn;
    protected Material(){}
    public Material(UUID negocioId,String codigo,String nombre,String descripcion,String unidadMedida){this.negocioId=negocioId;this.codigo=codigo;this.nombre=nombre;this.descripcion=descripcion;this.unidadMedida=unidadMedida;}
    public UUID getId(){return id;} public UUID getNegocioId(){return negocioId;} public String getCodigo(){return codigo;} public String getNombre(){return nombre;} public String getDescripcion(){return descripcion;} public String getUnidadMedida(){return unidadMedida;} public boolean isActivo(){return activo;} public OffsetDateTime getCreadoEn(){return creadoEn;} public OffsetDateTime getActualizadoEn(){return actualizadoEn;}
    public void actualizar(String codigo,String nombre,String descripcion,String unidadMedida,Boolean activo){this.codigo=codigo;this.nombre=nombre;this.descripcion=descripcion;this.unidadMedida=unidadMedida;if(activo!=null)this.activo=activo;}
    public void desactivar(){this.activo=false;}
}
