package ec.rmdetalles.materiales.api;
import ec.rmdetalles.materiales.domain.MovimientoMaterial; import java.math.BigDecimal; import java.time.OffsetDateTime; import java.util.UUID;
public record MovimientoMaterialResponse(UUID id,UUID materialId,String tipoCodigo,BigDecimal cantidad,String motivo,UUID registradoPor,OffsetDateTime creadoEn){public static MovimientoMaterialResponse from(MovimientoMaterial m){return new MovimientoMaterialResponse(m.getId(),m.getMaterialId(),m.getTipoCodigo(),m.getCantidad(),m.getMotivo(),m.getRegistradoPor(),m.getCreadoEn());}}
