# ADR-0001 — Arquitectura y decisiones base de la tienda

**Estado:** aceptada (documenta la arquitectura existente)  
**Fecha:** 5 de diciembre de 2026

## Contexto

Mercadito Doña Loly es una tienda pequeña cuyo objetivo principal es mostrar un catálogo y facilitar pedidos por WhatsApp. La solución existente utiliza un frontend estático, Supabase para datos y almacenamiento, y GitHub Pages para publicar la web.

## Decisión

Conservar la arquitectura actual y mejorarla de forma incremental:

- **Frontend:** HTML, CSS y JavaScript del sitio estático.
- **Publicación:** GitHub Pages desde el repositorio del proyecto.
- **Datos y contenido:** Supabase.
- **Imágenes:** almacenamiento de Supabase cuando corresponda.
- **Pedidos:** carrito en la web y envío del resumen por WhatsApp.
- **Administración:** panel web existente conectado a Supabase.

## Decisiones de producto relacionadas

- No exigir cuenta a los compradores.
- No introducir pagos en línea en esta etapa.
- Mantener WhatsApp como paso de confirmación del pedido.
- Cargar el catálogo de forma prioritaria y no bloquearlo con datos secundarios.
- Mantener tasas, conversor y decoraciones estacionales como módulos complementarios.

## Alternativas consideradas

1. **Reescribir o migrar toda la tienda:** se descarta por ahora porque aumenta el riesgo y no es necesario para mejorar la experiencia.
2. **Añadir un framework frontend:** se pospone; primero se aprovechará la estructura existente y se medirá si realmente hace falta.
3. **Añadir autenticación y pagos:** se descarta en esta fase porque no forman parte del flujo comercial acordado.

## Consecuencias

### Positivas
- Menos complejidad operativa.
- Se conserva la inversión y el trabajo ya realizado.
- Los cambios pueden publicarse en partes pequeñas y revisables.
- Se reduce el riesgo de interrumpir catálogo, carrito y pedidos.

### Límites y riesgos
- El frontend estático requiere cuidado al proteger operaciones administrativas.
- La disponibilidad depende de GitHub Pages, Supabase y WhatsApp.
- Las claves privadas nunca deben incluirse en HTML o JavaScript público.
- Las modificaciones del esquema de Supabase deben documentarse y probarse por separado.

## Reglas para futuras decisiones

- Cada cambio importante de arquitectura debe tener un ADR nuevo.
- Los cambios funcionales deben respetar el PRD.
- Preferir cambios pequeños, reversibles y verificables.
- No modificar datos reales, precios, zonas o reglas de entrega como parte de un rediseño visual.
