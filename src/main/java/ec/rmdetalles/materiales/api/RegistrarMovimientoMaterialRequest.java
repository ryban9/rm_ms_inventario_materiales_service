package ec.rmdetalles.materiales.api;
import jakarta.validation.constraints.*; import java.math.BigDecimal;
public record RegistrarMovimientoMaterialRequest(@NotBlank @Size(max=20) String tipoCodigo,@NotNull @DecimalMin(value="0.001") @Digits(integer=9,fraction=3) BigDecimal cantidad,@Size(max=240) String motivo){}
