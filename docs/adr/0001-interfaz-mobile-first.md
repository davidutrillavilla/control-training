# ADR-0001: Interfaz mobile-first

- **Estado:** Aceptada
- **Fecha:** 21/12/2026
- **Autores:** David
- **Aprobada por:** David (21/12/2026)

## Contexto

Control Training sirve para registrar los entrenamientos del gimnasio y el estado físico. Se usa sobre todo **en el propio gimnasio, desde el móvil**: entre serie y serie se apuntan los ejercicios, las series, las repeticiones y el peso. El escritorio queda para consultar la evolución y preparar rutinas.

El estándar ([02 · Adaptación a dispositivos](../estandares/02-diseno-ux.md#adaptación-a-dispositivos)) define el escritorio (1366 px o más) como diseño principal y la tableta (768 px o más) como mínimo usable. Solo exige *mobile-first* en las pantallas de cara al ciudadano. Esta aplicación no es un portal para ciudadanos, así que según el estándar no tendría que funcionar en el móvil.

## Decisión

La interfaz de Control Training se diseña **mobile-first**: el móvil (desde 360 px de ancho) es el dispositivo principal, y la tableta y el escritorio se adaptan a partir de él.

## Alternativas consideradas

| Alternativa | A favor | En contra |
|---|---|---|
| Mobile-first (elegida) | Cubre el uso real, que es en el gimnasio con el móvil | Se aparta del estándar; hay que comprobar hasta dónde llega OpenXava en pantallas pequeñas |
| Escritorio como dispositivo principal, como dice el estándar | Sin desviación; es el uso para el que OpenXava está más pensado | Apuntar los entrenamientos en el gimnasio sería incómodo o imposible |
| Aplicación móvil nativa aparte, más la web OpenXava | La mejor experiencia en el móvil | Dos aplicaciones que mantener; fuera del stack del estándar |

## Consecuencias

- **Ganamos:** la aplicación sirve para el uso principal, que es registrar el entrenamiento en el momento.
- **Riesgos:** la interfaz que genera OpenXava está pensada para el escritorio. Hay que comprobar cómo se ven en el móvil los listados, las fichas y las colecciones. Si algo no se puede adaptar con el tema visual y las anotaciones de vista, se documenta en otro ADR antes de tocar el código interno de OpenXava, que el estándar prohíbe.
- **Para aplicarla:**
  - Revisar en el móvil (360 px) cada pantalla nueva antes de darla por terminada.
  - En las pantallas que se usan en el gimnasio: pocos campos, botones grandes y cómodos de pulsar, y teclado numérico en los campos de peso y repeticiones.
  - Añadir "revisada en el móvil" a la definición de terminado del proyecto.

## Relación con el estándar

Se desvía de [02 · Diseño y experiencia de usuario › Adaptación a dispositivos](../estandares/02-diseno-ux.md#adaptación-a-dispositivos): el dispositivo principal pasa a ser el móvil en lugar del escritorio. Mantiene el resto del apartado: la aplicación también es usable en tableta y en escritorio.
