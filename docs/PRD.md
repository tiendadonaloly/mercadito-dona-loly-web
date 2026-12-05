# PRD — Mercadito Doña Loly

**Estado:** documento base del producto  
**Última actualización:** 5 de diciembre de 2026

## 1. Resumen

Mercadito Doña Loly es una tienda web ligera para mostrar el catálogo del negocio, ayudar al cliente a preparar su compra y enviar el pedido por WhatsApp. La web debe priorizar la claridad, la rapidez y una experiencia cómoda en teléfonos móviles.

## 2. Objetivos

- Permitir que los clientes encuentren productos y consulten sus precios.
- Facilitar la selección de productos y cantidades mediante un carrito.
- Preparar el pedido y enviarlo por WhatsApp para coordinar la compra.
- Mostrar información útil de tasas de cambio y una calculadora de conversión.
- Permitir que el equipo gestione productos, contenido y celebraciones desde el panel administrativo.
- Mantener una experiencia rápida y comprensible, especialmente en móviles.

## 3. Usuarios principales

- **Compradores:** familias y clientes que consultan el catálogo desde el teléfono.
- **Administradores del negocio:** personas autorizadas que actualizan productos, precios, imágenes y contenido de la tienda.

## 4. Recorrido principal del comprador

1. Abre la tienda sin necesidad de crear una cuenta.
2. Consulta las tasas de cambio y la información principal.
3. Busca productos o navega por categorías.
4. Añade productos y cantidades al carrito.
5. Revisa el pedido y los datos de entrega disponibles.
6. Envía el pedido por WhatsApp para confirmar los detalles con el negocio.

La web no debe presentar el pago en línea como una función disponible. La coordinación del pedido se realiza por WhatsApp.

## 5. Funciones y requisitos

### Catálogo
- Cargar los productos activos desde Supabase.
- Mostrar nombre, imagen, precio y categoría cuando esos datos estén disponibles.
- Permitir búsqueda de productos y filtrado por categorías.
- Mantener una presentación usable en pantallas pequeñas.

### Carrito y pedido
- Añadir, quitar y modificar cantidades.
- Mostrar un resumen claro del pedido.
- Permitir continuar por WhatsApp con el pedido preparado.
- Mostrar de forma comprensible las opciones de entrega y sus importes configurados.

### Tasas y conversor
- Mostrar la información de tasas disponible de elTOQUE.
- Mantener la tarjeta de tasas compacta para no desplazar innecesariamente el catálogo.
- Ofrecer el conversor de monedas sin confundirlo con un método de pago.
- Indicar la fuente y la fecha de actualización cuando los datos estén disponibles.

### Contenido estacional
- Mostrar la decoración correspondiente a la celebración activa en el panel.
- Mantener una ilustración diferenciada para cada celebración configurada.
- No mostrar decoraciones si no hay una celebración activa.

### Administración
- Conservar el panel administrativo existente.
- Permitir gestionar los productos y contenidos que ya soporta el panel.
- Mantener las acciones existentes de activar, editar y eliminar celebraciones.
- No exponer credenciales privadas en el frontend.

## 6. Principios de experiencia y diseño

- **Primero móvil:** diseñar y comprobar primero en pantallas estrechas.
- **Jerarquía clara:** destacar búsqueda, productos, precios y acciones principales.
- **Consistencia:** reutilizar estilos, tamaños, espaciados y estados de interacción.
- **Accesibilidad:** contraste suficiente, textos legibles, controles identificables y etiquetas claras.
- **Sencillez:** evitar pasos, ventanas o elementos decorativos que dificulten comprar.
- **Rendimiento:** priorizar que el catálogo aparezca rápido; los datos secundarios no deben bloquearlo.
- **Honestidad:** mostrar estados de carga, errores y datos desactualizados sin inventar información.

La referencia de diseño será una interfaz limpia y coherente inspirada en buenas prácticas de interfaces móviles (incluidas las HIG de Apple como referencia, no como obligación de copiar patrones exclusivos de iOS). Se aplicarán criterios de calidad frontend tipo Impeccable cuando estén disponibles; no se añadirá una dependencia solo por adoptar una herramienta.

## 7. Restricciones técnicas conocidas

- Frontend web estático publicado mediante GitHub Pages.
- Supabase como fuente de datos y almacenamiento de imágenes.
- WhatsApp como canal para enviar pedidos.
- No requiere cuenta de cliente ni autenticación para comprar.
- No se implementará pago en línea en esta etapa.
- Se conservarán las tablas, datos y configuraciones actuales de Supabase salvo que una modificación esté justificada y aprobada.

## 8. Fuera de alcance por ahora

- Aplicación móvil nativa.
- Registro o inicio de sesión de compradores.
- Pasarela de pago o cobro con tarjeta.
- Reescritura completa del sitio o migración de plataforma.
- Cambios de precios, zonas de entrega o datos comerciales sin confirmación del negocio.

## 9. Criterios de aceptación

- La tienda abre y el catálogo se muestra sin esperar a que terminen de cargar los módulos secundarios.
- Buscar y filtrar productos funciona en móvil y escritorio.
- El carrito conserva cantidades y genera un mensaje de pedido legible para WhatsApp.
- Las tasas y el conversor se presentan de forma compacta y legible.
- Las celebraciones activas muestran su decoración correspondiente; las inactivas no aparecen.
- El panel conserva sus funciones actuales.
- No hay credenciales privadas expuestas en los archivos públicos.
- Los cambios visuales no rompen el flujo de compra existente.

## 10. Estrategia de validación

Antes de publicar cambios de interfaz, revisar:
- móvil estrecho y móvil ancho;
- escritorio;
- carga del catálogo;
- búsqueda y filtros;
- añadir, modificar y quitar productos del carrito;
- mensaje final de WhatsApp;
- tasas y conversor;
- activación de una celebración desde el panel.

Registrar cualquier limitación que no pueda comprobarse automáticamente y no declarar una prueba como superada sin ejecutarla.
