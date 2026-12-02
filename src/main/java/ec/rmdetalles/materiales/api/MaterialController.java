package ec.rmdetalles.materiales.api;
import ec.rmdetalles.materiales.service.MaterialService; import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.List; import java.util.UUID;
@RestController @RequestMapping("/api/v1/inventario/materiales")
public class MaterialController {
 private final MaterialService service; public MaterialController(MaterialService service){this.service=service;}
 @GetMapping("/tipos-movimiento")
 public List<TipoMovimientoMaterialResponse> tiposMovimiento(){return service.listarTiposMovimiento();}
 @GetMapping public List<MaterialResponse> listar(@RequestParam(defaultValue="false") boolean soloActivos){return service.listar(soloActivos);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public MaterialResponse crear(@Valid @RequestBody MaterialRequest r){return service.crear(r);}
 @GetMapping("/{id}") public MaterialResponse obtener(@PathVariable UUID id){return service.obtener(id);}
 @PutMapping("/{id}") public MaterialResponse actualizar(@PathVariable UUID id,@Valid @RequestBody MaterialRequest r){return service.actualizar(id,r);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void desactivar(@PathVariable UUID id){service.desactivar(id);}
 @GetMapping("/{id}/movimientos") public List<MovimientoMaterialResponse> movimientos(@PathVariable UUID id){return service.listarMovimientos(id);}
 @PostMapping("/{id}/movimientos") @ResponseStatus(HttpStatus.CREATED) public MovimientoMaterialRegistradoResponse registrar(@PathVariable UUID id,@Valid @RequestBody RegistrarMovimientoMaterialRequest r){return service.registrarMovimiento(id,r);}
}
