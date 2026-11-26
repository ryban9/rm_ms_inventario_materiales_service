# inventario-materiales-service

Microservicio Spring Boot para administrar materiales e insumos e ingresar movimientos manuales por negocio. No calcula recetas ni descuenta materiales automáticamente al producir o vender productos.

## Requisitos

- Java 21
- PostgreSQL/Supabase con `estructura_multiempresa_limpia.sql` aplicado
- Variables `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `SUPABASE_ISSUER_URI`, `SUPABASE_JWK_SET_URI`
- Usuario con permisos `INVENTARIO_CONSULTAR` para GET y `MATERIALES_GESTIONAR` para crear, actualizar, desactivar y registrar movimientos
- Ejecuta opcionalmente `src/main/resources/db/seed_inventario_materiales_defaults.sql` para insertar tipos estándar faltantes en los negocios activos

Puerto local por defecto: `8086`.

Todas las solicitudes de negocio llevan `Authorization: Bearer <access_token>` y `X-Negocio-Codigo: RMD` (o el negocio habilitado). Los orígenes web deben existir en `frontends_negocio` para CORS.

## Endpoints

| Método | Ruta | Uso |
|---|---|---|
| GET | `/api/v1/inventario/materiales?soloActivos=true` | Listar materiales y existencias |
| POST | `/api/v1/inventario/materiales` | Crear material |
| GET | `/api/v1/inventario/materiales/{id}` | Consultar material |
| PUT | `/api/v1/inventario/materiales/{id}` | Editar material o cambiar `activo` |
| DELETE | `/api/v1/inventario/materiales/{id}` | Desactivar material |
| GET | `/api/v1/inventario/materiales/{id}/movimientos` | Historial de movimientos |
| POST | `/api/v1/inventario/materiales/{id}/movimientos` | Registrar entrada, consumo o ajuste |

La cantidad debe ser positiva y admite hasta tres decimales. El tipo define el signo del cambio. El servicio bloquea concurrentemente la fila de inventario, no permite stock negativo y registra cambios e historial en una transacción. Para reactivar un material, usa PUT con `activo: true`.

### Ejemplo de material

```json
{
  "codigo": "FLOR-001",
  "nombre": "Rosas artificiales",
  "descripcion": "Rosas color crema",
  "unidadMedida": "unidad"
}
```

### Ejemplo de movimiento

```json
{
  "tipoCodigo": "ENTRADA",
  "cantidad": 25.500,
  "motivo": "Compra inicial"
}
```
