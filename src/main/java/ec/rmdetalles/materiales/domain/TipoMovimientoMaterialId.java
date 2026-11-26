package ec.rmdetalles.materiales.domain;
import java.io.Serializable; import java.util.Objects; import java.util.UUID;
public class TipoMovimientoMaterialId implements Serializable {
    private UUID negocioId; private String codigo;
    public TipoMovimientoMaterialId(){} public TipoMovimientoMaterialId(UUID negocioId,String codigo){this.negocioId=negocioId;this.codigo=codigo;}
    @Override public boolean equals(Object o){if(this==o)return true;if(!(o instanceof TipoMovimientoMaterialId x))return false;return Objects.equals(negocioId,x.negocioId)&&Objects.equals(codigo,x.codigo);}
    @Override public int hashCode(){return Objects.hash(negocioId,codigo);}
}
