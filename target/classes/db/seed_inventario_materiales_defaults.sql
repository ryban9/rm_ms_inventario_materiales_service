-- Añade los tipos iniciales de movimiento para los negocios activos sin
-- sobrescribir configuraciones existentes.
BEGIN;
INSERT INTO rm_detalles.tipos_movimiento_material (negocio_id,codigo,nombre,factor_stock,activo)
SELECT n.id,t.codigo,t.nombre,t.factor_stock,TRUE
FROM rm_detalles.negocios n
CROSS JOIN (VALUES
 ('ENTRADA','Entrada',1),
 ('CONSUMO','Consumo',-1),
 ('AJUSTE_POSITIVO','Ajuste positivo',1),
 ('AJUSTE_NEGATIVO','Ajuste negativo',-1)
) AS t(codigo,nombre,factor_stock)
WHERE n.activo=TRUE
ON CONFLICT (negocio_id,codigo) DO NOTHING;
COMMIT;
