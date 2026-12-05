# Revisión frontend inicial — 5 de diciembre de 2026

**Tipo de revisión:** inspección estática del código fuente de `index.html`.  
**Alcance:** storefront público.  
**Importante:** no se realizó una prueba visual en navegador ni una prueba funcional automatizada. Los puntos siguientes son observaciones del código, no una certificación de funcionamiento.

## Lo que ya está presente

- Existe una estructura semántica con un elemento `main`.
- Hay una etiqueta viewport para adaptar la página a móviles.
- Se encuentran estilos de foco y una regla para `prefers-reduced-motion`.
- Las imágenes incluyen atributos `alt` en el marcado inspeccionado.
- El flujo incluye catálogo, búsqueda, filtros, carrito, formulario de pedido y acceso a WhatsApp.
- La tarjeta de tasas, el conversor y la decoración estacional están separados en secciones o componentes identificables.
- El diseño utiliza variables de color de marca y estilos específicos para móvil.

## Oportunidades detectadas en el código

### 1. Simplificar la hoja de estilos
La hoja de estilos principal contiene reglas repetidas o redefinidas para secciones como tasas, hero y catálogo. Esto puede ser intencional por la evolución del diseño, pero aumenta el riesgo de que una regla posterior anule otra.

**Acción recomendada:** consolidar gradualmente las reglas duplicadas, comprobando cada cambio en móvil y escritorio. No hacer una limpieza masiva junto con cambios visuales.

### 2. Mantener la tarjeta de tasas secundaria
La tarjeta de elTOQUE ya tiene ajustes de tamaño recientes. Debe seguir siendo fácil de leer, pero no competir en altura con el catálogo.

**Acción recomendada:** validar visualmente su altura real en un teléfono y ajustar solo si todavía domina demasiado la primera pantalla.

### 3. Revisar jerarquía del primer pantallazo
El encabezado, las tasas y el hero aparecen antes del catálogo. Esa secuencia puede ser útil, pero el espacio vertical total debe permitir que el usuario llegue pronto a los productos.

**Acción recomendada:** medir en móvil cuánto contenido del catálogo queda visible al abrir la tienda y priorizar la búsqueda y los productos.

### 4. Accesibilidad de controles
El código incluye algunos fundamentos de accesibilidad, pero una inspección estática no confirma que todos los botones, campos, modales y controles dinámicos tengan nombres accesibles, foco correcto y anuncios de estado.

**Acción recomendada:** revisar de forma dirigida el formulario de pedido, el modal de producto, el carrito y los controles de filtros.

## Orden de trabajo propuesto

1. Revisión visual del primer pantallazo en móvil.
2. Ajuste fino de encabezado, tasas y hero para reducir desplazamiento innecesario.
3. Revisión de tarjetas de producto y controles de catálogo.
4. Revisión de carrito, formulario y modal con teclado y lector de pantalla cuando sea posible.
5. Consolidación gradual de CSS repetido, con comprobaciones entre cada paso.

## Criterio para aprobar cambios

Un cambio se considera listo solo si mantiene el flujo de compra, no altera datos comerciales y se ha validado en los tamaños de pantalla disponibles. Si solo se inspeccionó el código, debe describirse como revisión estática, no como prueba visual superada.
