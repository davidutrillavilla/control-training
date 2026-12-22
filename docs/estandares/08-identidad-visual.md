# 08 · Identidad visual «Verde energía»

Identidad visual propia de las aplicaciones personales de David (Control Training, GestHogar y las que vengan). Fija colores, tipografía y formas, y cómo se aplican en las pantallas de OpenXava.

**Relación con [02 · Diseño y experiencia de usuario](02-diseno-ux.md):** en las aplicaciones personales, esta identidad **sustituye** a la del Manual de identidad visual de Gestión 400 (colores, tipografías, radios y sombras). El resto del 02 (estructura de pantalla, patrones, tablas, formularios, accesibilidad) se sigue aplicando igual.

- **Versión:** 1.0
- **Fecha:** 22/12/2026
- **Aprobada por:** David

## 1. Idea

Salud, energía y progreso. Un verde vivo como color de marca, con un verde bosque casi negro para dar peso y grises acero para el resto. Interfaz limpia, mucho blanco y el color reservado para lo importante.

## 2. Colores

### Paleta de marca

| Token | Nombre | Valor | Uso |
|---|---|---|---|
| `--ct-verde` | Verde energía | `#22C55E` | Marca: logotipo, pestaña o menú activo, campo con el foco, gráficos. **Nunca para texto sobre blanco** (contraste 2,3:1). |
| `--ct-verde-accion` | Verde acción | `#15803D` | Botón principal, enlaces, iconos de acción. Texto blanco encima (5,0:1). |
| `--ct-verde-accion-hover` | Verde acción oscuro | `#166534` | Botón principal al pasar el ratón o pulsarlo. |
| `--ct-bosque` | Verde bosque | `#052E1B` | Barra superior, títulos y texto principal fuerte. |
| `--ct-menta` | Menta | `#ECFDF3` | Fondos suaves de marca: fila seleccionada, tarjeta destacada. |

### Neutros

| Token | Nombre | Valor | Uso |
|---|---|---|---|
| `--ct-texto` | Texto | `#111827` | Texto normal. |
| `--ct-acero` | Gris acero | `#4B5563` | Etiquetas de campo y textos secundarios (7,6:1). |
| `--ct-gris-suave` | Gris suave | `#9CA3AF` | Textos de ayuda y campos vacíos. No para información importante. |
| `--ct-borde-campo` | Borde de campo | `#D1D5DB` | Borde de campos de formulario. |
| `--ct-borde` | Borde | `#E5E7EB` | Separadores y bordes de tarjetas y tablas. |
| `--ct-fondo` | Fondo | `#F9FAFB` | Fondo de la página. |
| `--ct-blanco` | Blanco | `#FFFFFF` | Tarjetas, formularios, tablas. |

### Colores de estado

El verde es el color de la marca, así que el estado «correcto» no puede depender solo del color: lleva siempre **icono y borde**. El naranja queda libre para los avisos.

| Estado | Texto / icono | Fondo | Borde | Icono |
|---|---|---|---|---|
| Correcto | `#14532D` | `#ECFDF3` | `#BBF7D0` | círculo con check |
| Aviso | `#9A3412` | `#FFF7ED` | `#FED7AA` | triángulo de alerta |
| Error | `#B91C1C` | `#FEF2F2` | `#FECACA` | círculo con aspa |
| Información | `#1D4ED8` | `#EFF6FF` | `#BFDBFE` | círculo con «i» |

Todos los pares texto/fondo cumplen contraste AA (4,5:1 o más).

### Proporción

| Blanco y neutros | Verdes de marca | Estados y acentos |
|---|---|---|
| 70 % | 25 % | 5 % |

Regla práctica: **un solo botón verde por pantalla** (la acción principal). El resto de botones, en estilo secundario (borde gris, texto bosque).

## 3. Tipografía

| Uso | Fuente | Pesos | Tamaño (móvil / escritorio) |
|---|---|---|---|
| Nombre de la aplicación | Montserrat | 700 | 15 / 18 px |
| Títulos de pantalla | Montserrat | 700 | 18 / 22 px |
| Títulos de sección | Montserrat | 500 | 15 / 16 px |
| Botones | Montserrat | 700 (principal), 500 (secundario) | 14 px |
| Textos, campos, tablas | Inter | 400, 500 | 14 px (nunca menos de 12 px) |
| Etiquetas de campo | Inter | 400 | 12–13 px, color acero |

- Las dos fuentes son de Google Fonts (licencia libre SIL OFL).
- Mayúsculas y minúsculas normales (tipo frase): nada de títulos en MAYÚSCULAS.
- Fuente de respaldo: `system-ui, sans-serif`.

## 4. Formas y espacios

| Elemento | Valor |
|---|---|
| Radio de campos y botones | 8 px |
| Radio de tarjetas | 12 px |
| Radio de diálogos | 16 px |
| Escala de espaciado | 4 · 8 · 12 · 16 · 24 · 32 · 48 px |
| Bordes | 1 px; 2 px en verde energía para el campo con el foco |
| Sombras | Casi ninguna. Solo en diálogos y menús: `0 8px 24px rgba(5, 46, 27, .12)` |
| Zona táctil mínima | 44 × 44 px (el móvil se usa en el gimnasio) |

## 5. Iconos y logotipo

- **Iconos:** estilo de línea (*outline*), del mismo grosor, en acero o en verde acción si son una acción.
- **Logotipo provisional:** cuadrado de esquinas redondeadas (8 px) en verde energía con un icono de latido (*heartbeat*) en verde bosque, seguido del nombre de la aplicación en Montserrat 700. Cada aplicación cambia el icono (Control Training: latido; GestHogar: casa) y mantiene el resto.
- Sobre la barra verde bosque, el nombre va en blanco.

## 6. Estructura de pantalla

- **Barra superior:** fondo verde bosque, logotipo y nombre en blanco, menú a la derecha.
- **Sin nombres de clases en la barra superior.** No se muestran las pestañas de módulos que OpenXava pone arriba (una por cada clase visitada: «Cardio», «Superior»…). Se navega con el menú lateral. En OpenXava se ocultan en `custom.css` con `#module_header_left .module-header-tab { display: none; }`. **Obligatorio.**
- **Pestañas o menú activo:** texto bosque en 500 y subrayado de 3 px en verde energía.
- **Formularios:** fondo blanco en tarjeta de radio 12 px sobre el fondo gris claro de la página.
- **Botones al pie:** principal (verde acción) primero, secundario al lado.
- **Mensajes:** con los colores de estado, icono a la izquierda y texto corto.

## 7. Tokens CSS para OpenXava

Los tokens se ponen en `src/main/webapp/xava/style/custom.css` de cada aplicación. Ningún color suelto en el código: siempre `var(--ct-...)`.

```css
:root {
    /* Marca */
    --ct-verde: #22C55E;
    --ct-verde-accion: #15803D;
    --ct-verde-accion-hover: #166534;
    --ct-bosque: #052E1B;
    --ct-menta: #ECFDF3;
    /* Neutros */
    --ct-texto: #111827;
    --ct-acero: #4B5563;
    --ct-gris-suave: #9CA3AF;
    --ct-borde-campo: #D1D5DB;
    --ct-borde: #E5E7EB;
    --ct-fondo: #F9FAFB;
    --ct-blanco: #FFFFFF;
    /* Estados */
    --ct-ok-texto: #14532D;    --ct-ok-fondo: #ECFDF3;    --ct-ok-borde: #BBF7D0;
    --ct-aviso-texto: #9A3412; --ct-aviso-fondo: #FFF7ED; --ct-aviso-borde: #FED7AA;
    --ct-error-texto: #B91C1C; --ct-error-fondo: #FEF2F2; --ct-error-borde: #FECACA;
    --ct-info-texto: #1D4ED8;  --ct-info-fondo: #EFF6FF;  --ct-info-borde: #BFDBFE;
    /* Formas */
    --ct-radio: 8px;
    --ct-radio-tarjeta: 12px;
    --ct-radio-dialogo: 16px;
    /* Tipografía */
    --ct-fuente-titulos: 'Montserrat', system-ui, sans-serif;
    --ct-fuente-texto: 'Inter', system-ui, sans-serif;
}
```

## 8. Pendiente

- Tema oscuro: por definir. Mientras tanto, las aplicaciones usan solo el tema claro.
- Logotipo definitivo: por diseñar.
