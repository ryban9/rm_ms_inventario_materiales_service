package ec.rmdetalles.materiales.api;
import ec.rmdetalles.materiales.config.NegocioContext;
import ec.rmdetalles.materiales.service.PaginacionJdbc;
import ec.rmdetalles.materiales.service.MaterialService;
import ec.rmdetalles.materiales.domain.*;
import jakarta.persistence.EntityManager;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@RestController
@Transactional(readOnly=true)
public class ListadosController {
 private final PaginacionJdbc paginas;private final MaterialService servicio;private final EntityManager em;
 public ListadosController(PaginacionJdbc paginas,MaterialService servicio,EntityManager em){this.paginas=paginas;this.servicio=servicio;this.em=em;}
 @GetMapping("/api/v1/inventario/materiales/pagina")
 public Pagina<MaterialResponse> listar(@RequestParam Map<String,String> consulta){
  var f=paginas.filtro("FROM rm_detalles.materiales p LEFT JOIN rm_detalles.inventario_materiales i ON i.material_id=p.id AND i.negocio_id=p.negocio_id","p.negocio_id=?",List.of(NegocioContext.getRequired()),consulta)
   .texto("p.codigo","p.nombre","p.descripcion").fechas("p.creado_en");
  if(f.valor("estado").equals("activos"))f.condicion("p.activo=TRUE");if(f.valor("estado").equals("inactivos"))f.condicion("p.activo=FALSE");
  if(f.valor("stock").equals("agotado"))f.condicion("coalesce(i.stock_actual,0)=0");
  if(f.valor("stock").equals("disponible"))f.condicion("coalesce(i.stock_actual,0)>0");
  return f.pagina("p.id","p.nombre,p.id",servicio::obtener,"count(*) FILTER(WHERE p.activo) AS \"activos\",count(*) FILTER(WHERE p.activo AND coalesce(i.stock_actual,0)=0) AS \"sinExistencias\"");
 }
 @GetMapping("/api/v1/inventario/materiales/{id}/movimientos/pagina")
 public Pagina<MovimientoMaterialResponse> movimientos(@PathVariable UUID id,@RequestParam Map<String,String> consulta){
  servicio.obtener(id);
  var f=paginas.filtro("FROM rm_detalles.movimientos_materiales m","m.negocio_id=? AND m.material_id=?",List.of(NegocioContext.getRequired(),id),consulta)
   .texto("m.tipo_codigo","m.motivo").fechas("m.creado_en");
  if(!f.valor("tipo").isEmpty())f.condicion("m.tipo_codigo=?",f.valor("tipo"));
  return f.pagina("m.id","m.creado_en DESC,m.id DESC",uuid->MovimientoMaterialResponse.from(em.find(MovimientoMaterial.class,uuid)),null);
 }
}
