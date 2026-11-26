package ec.rmdetalles.materiales.api;
import ec.rmdetalles.materiales.domain.Material; import java.math.BigDecimal; import java.time.OffsetDateTime; import java.util.UUID;
public record MaterialResponse(UUID id,String codigo,String nombre,String descripcion,String unidadMedida,boolean activo,BigDecimal stockActual,OffsetDateTime creadoEn,OffsetDateTime actualizadoEn){
 public static MaterialResponse from(Material m,BigDecimal stock){return new MaterialResponse(m.getId(),m.getCodigo(),m.getNombre(),m.getDescripcion(),m.getUnidadMedida(),m.isActivo(),stock==null?BigDecimal.ZERO.setScale(3):stock,m.getCreadoEn(),m.getActualizadoEn());}
}
