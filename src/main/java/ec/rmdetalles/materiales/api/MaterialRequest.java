package ec.rmdetalles.materiales.api;
import jakarta.validation.constraints.*;
public record MaterialRequest(@NotBlank @Size(max=50) String codigo,@NotBlank @Size(max=160) String nombre,@Size(max=5000) String descripcion,@NotBlank @Size(max=20) String unidadMedida,Boolean activo){}
