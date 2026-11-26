package ec.rmdetalles.materiales.api;
import java.math.BigDecimal;
public record MovimientoMaterialRegistradoResponse(MovimientoMaterialResponse movimiento,BigDecimal variacionStock,BigDecimal stockActual){}
