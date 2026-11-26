package ec.rmdetalles.materiales.domain;
import java.io.Serializable; import java.util.Objects; import java.util.UUID;
public class InventarioMaterialId implements Serializable {
    private UUID negocioId; private UUID materialId;
    public InventarioMaterialId(){} public InventarioMaterialId(UUID negocioId,UUID materialId){this.negocioId=negocioId;this.materialId=materialId;}
    @Override public boolean equals(Object o){if(this==o)return true;if(!(o instanceof InventarioMaterialId x))return false;return Objects.equals(negocioId,x.negocioId)&&Objects.equals(materialId,x.materialId);}
    @Override public int hashCode(){return Objects.hash(negocioId,materialId);}
}
