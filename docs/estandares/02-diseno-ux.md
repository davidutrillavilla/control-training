# 02 · Diseño y experiencia de usuario

Aplica el Manual de identidad visual v1.0 a la interfaz de las aplicaciones de gestión. Donde el manual da recomendaciones para documentos, aquí se concretan para pantallas.

**Cómo se aplica con OpenXava:** la interfaz la genera OpenXava a partir de las entidades. Estas reglas se cumplen de tres formas:

1. **Tema visual de `g400-core`**: colores, tipografías, radios y sombras, iguales para todas las aplicaciones.
2. **Anotaciones de vista** en las entidades (`@View`, `@Tab`…): qué campos aparecen, en qué orden y agrupados cómo.
3. **Editores y acciones comunes** de `g400-core` para lo que OpenXava no trae de serie (p. ej. campo NIF con validación, selector de entidad y ejercicio).

Si una regla de este documento no se puede cumplir con OpenXava sin modificar su código interno, se documenta la excepción en un ADR.

## Identidad visual en la aplicación

| Elemento | Regla | Nivel |
|---|---|---|
| Colores | Usar solo los tokens del manual (sección 7). Nunca colores sueltos en el código. | Obligatorio |
| Color de acción principal | Azul Primario `#0052CC` (botones principales, enlaces, elemento activo del menú) | Obligatorio |
| Barra superior | Fondo blanco con logotipo en color, o Azul Marino `#001B5D` con logotipo blanco | Obligatorio |
| Acentos | Naranja `#FF6B35` solo para avisos o un dato a resaltar; Verde `#00C851` solo para estados correctos | Obligatorio |
| Proporción | 60 % blanco y neutros, 30 % azules, 10 % acentos | Recomendado |
| Tipografía | Poppins (600 y 700) en títulos y botones; Inter (400, 600, 700) en textos, tablas y formularios | Obligatorio |
| Esquinas | Radios de 8 px (campos, botones), 12 px (tarjetas), 16 px (diálogos) | Recomendado |
| Sombras | Suaves y teñidas de azul `rgba(0, 82, 204, .08–.25)`; nunca negras | Recomendado |
| Espaciado | Escala de 4 px: 4 · 8 · 16 · 24 · 32 · 48 | Obligatorio |
| Iconos | Font Awesome 6 sólido, en Azul Primario o blanco sobre azul | Recomendado |

Los tokens se publican en el tema visual de `g400-core` (ver [04 · Tecnologías](04-tecnologias.md#openxava)) para que todas las aplicaciones usen exactamente los mismos valores.

### Colores de estado

El manual no define colores de error y aviso para interfaces. Se proponen estos, que cumplen contraste AA sobre blanco:

| Estado | Texto / borde | Fondo |
|---|---|---|
| Error | `#B3261E` | `#FDECEA` |
| Aviso | `#8A4B00` | `#FFF4E5` |
| Correcto | `#0B5D2C` | `#E6F9EE` |
| Información | `#003D99` | `#EAF2FA` |

## Estructura de pantalla

Todas las aplicaciones comparten el mismo esqueleto:

```
┌──────────────────────────────────────────────────────────────┐
│ Logo · Aplicación      Entidad ▾  Ejercicio ▾   Buscar   👤 ▾ │  Barra superior
├──────────┬───────────────────────────────────────────────────┤
│          │ Inicio › Tributos › Recibos            [Acciones]  │  Migas + acciones
│  Menú    ├───────────────────────────────────────────────────┤
│  lateral │                                                   │
│ (plegable)│                 Contenido                         │
│          │                                                   │
└──────────┴───────────────────────────────────────────────────┘
```

- **Selector de entidad y ejercicio** siempre visible en la barra superior. Cambiar de entidad o ejercicio recarga el contexto y se nota claramente en pantalla.
- **Búsqueda global** (atajo `Ctrl + K`) por tercero, expediente, recibo o NIF.
- **Menú lateral** agrupado por áreas funcionales; se puede plegar para ganar espacio.
- **Migas de pan** en todas las pantallas por debajo del primer nivel.
- **Entorno visible:** en desarrollo, pruebas y preproducción aparece una banda de color con el nombre del entorno, para no confundirlo con producción.

## Patrones de pantalla

Cada aplicación se construye combinando estos patrones. No se crean patrones nuevos sin acordarlos.

| Patrón | Uso | Elementos fijos | En OpenXava |
|---|---|---|---|
| **Listado con filtros** | Buscar y consultar registros | Filtros, tabla, paginación, exportar, acciones por fila y en bloque | Modo lista del módulo, configurado con `@Tab` |
| **Ficha** | Ver y editar un registro | Cabecera con identificador y estado, bloques o pestañas, historial de cambios, Guardar / Cancelar | Modo detalle, con `@View` y grupos o secciones |
| **Asistente** | Procesos con pasos (alta de expediente, liquidación) | Indicador de pasos, validación por paso, resumen final antes de confirmar | Entidad transitoria y acciones encadenadas; componente común en `g400-core` |
| **Proceso por lotes** | Generación de padrones, remesas, cálculos masivos | Parámetros, previsualización, ejecución en segundo plano con progreso, informe de resultados | Acción `OXServiceAction` que pasa los parámetros al servicio, que lanza el proceso; la acción muestra su estado |
| **Panel** | Página de inicio de cada área | Tareas pendientes, accesos directos, indicadores clave | Módulo de inicio con *dashboard* propio de `g400-core` |

## Formularios

- Etiqueta siempre visible encima del campo (nunca solo un *placeholder*).
- Campos obligatorios marcados con `*` y explicados al principio del formulario.
- Validación al salir del campo y al guardar; el mensaje de error dice cómo corregirlo («El NIF debe tener 9 caracteres»), no solo que está mal.
- Formato español: fechas `dd/mm/aaaa`, importes `1.234,56 €`, decimales con coma.
- Validadores comunes compartidos: NIF/NIE/CIF, IBAN, referencia catastral, código postal, email, teléfono.
- Al salir de una ficha con cambios sin guardar, se pide confirmación.
- Navegación completa con teclado: `Tab` en orden lógico, `Enter` para confirmar en diálogos, `Esc` para cancelar.

## Tablas

- Cabecera fija al desplazar, columnas ordenables y redimensionables.
- Números e importes alineados a la derecha; textos a la izquierda.
- Filas alternas blanco / Gris 100 `#F4F6F8`, como en el manual.
- Paginación en servidor a partir de 100 filas; el usuario elige 25, 50 o 100 por página.
- Selección múltiple con casilla para acciones en bloque.
- Las columnas visibles y el orden se recuerdan por usuario.

## Mensajes y acciones irreversibles

- Confirmaciones solo para acciones que no se pueden deshacer (anular, emitir, firmar, enviar a la AGE). El botón dice la acción («Anular recibo»), nunca «Aceptar».
- Notificaciones breves (*toast*) para operaciones correctas; mensajes fijos en la página para errores.
- Los errores técnicos nunca se muestran tal cual: mensaje comprensible más un código de incidencia para soporte.

## Accesibilidad

| Requisito | Nivel |
|---|---|
| WCAG 2.1 AA (RD 1112/2018) | Obligatorio |
| Contraste mínimo 4,5:1 en texto (los tokens del manual ya lo cumplen) | Obligatorio |
| Todo usable con teclado y foco visible | Obligatorio |
| Formularios con `label`, errores asociados con `aria-describedby` | Obligatorio |
| Declaración de accesibilidad publicada | Obligatorio en apps de cara al ciudadano |
| Pruebas automáticas con axe en CI | Obligatorio |

## Adaptación a dispositivos

- Diseño principal para escritorio (1366 px o más), que es donde trabaja el tramitador.
- Usable en tableta (768 px o más).
- Las pantallas de cara al ciudadano (portal del contribuyente, portal del empleado) son *mobile-first*.

## Idiomas

- Todos los textos de la interfaz (etiquetas de campos, acciones y mensajes) en los ficheros `i18n` de OpenXava; nunca escritos directamente en el código.
- Castellano por defecto; preparado para valenciano, catalán, gallego y euskera.
