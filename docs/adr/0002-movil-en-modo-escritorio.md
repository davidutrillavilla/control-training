# ADR-0002: Usar el móvil en modo "sitio de escritorio"

- **Estado:** Aceptada
- **Fecha:** 22/12/2026
- **Autores:** David
- **Aprobada por:** David (22/12/2026)

## Contexto

El [ADR-0001](0001-interfaz-mobile-first.md) decidió que la interfaz sea *mobile-first*, porque la aplicación se usa sobre todo en el gimnasio con el móvil.

Al arrancar la aplicación se comprobó que **OpenXava libre no tiene interfaz para móviles**. OpenXava detecta el móvil por el *user-agent* del navegador (`Android … Mobile` o `iPhone`) y, en lugar de la aplicación, muestra *"La interfaz de usuario para móviles sólo está disponible en XavaPro"*. La interfaz móvil es de la edición de pago.

Se probó con la aplicación arrancada (21-22/12/2026):

| Navegador | Resultado en `/m/SignIn` |
|---|---|
| Chrome de Android normal | Mensaje de XavaPro |
| Chrome de Android en modo "sitio de escritorio" (user-agent de ordenador) | Pantalla de inicio de sesión normal |

## Decisión

En el móvil, la aplicación se usa con la opción **"Sitio de escritorio"** del navegador (Chrome: menú ⋮ → *Sitio de escritorio*; Safari: *aA* → *Solicitar sitio de escritorio*). Se mantiene OpenXava libre y su interfaz normal.

## Alternativas consideradas

| Alternativa | A favor | En contra |
|---|---|---|
| Modo "sitio de escritorio" (elegida) | Sin coste; todo dentro de OpenXava y del estándar | Hay que activarlo en el navegador; la interfaz no está pensada para pantallas pequeñas |
| Comprar XavaPro | Interfaz móvil oficial | Licencia de pago para una aplicación personal |
| Pantallas del gimnasio fuera de OpenXava | Interfaz móvil a medida | Otro framework de interfaz: se aparta del estándar 04 y duplica trabajo |

## Consecuencias

- **Ganamos:** seguimos con OpenXava libre, sin coste ni otro framework.
- **Riesgos:**
  - El navegador muestra la página con ancho de escritorio (unos 980 px) y hay que ampliar con los dedos. Apuntar datos en el gimnasio será menos cómodo que con una interfaz móvil de verdad.
  - Si el navegador olvida la opción, vuelve a salir el mensaje de XavaPro. En Chrome se puede dejar fijada por sitio.
  - Si una versión futura de OpenXava detecta el móvil de otra forma (por ejemplo, por el ancho de pantalla), esta solución puede dejar de servir. Hay que comprobarlo en cada actualización de OpenXava.
- **Para aplicarla:**
  - Las pantallas que se usan en el gimnasio deben verse bien a ~980 px de ancho ampliado en el móvil: pocos campos, grandes y legibles. Lo pedido en el ADR-0001 sigue valiendo como guía de diseño.
  - La revisión "en el móvil" de cada pantalla se hace en modo sitio de escritorio.
  - Si la experiencia resulta mala con el uso real, se replantea con un nuevo ADR (XavaPro o pantallas propias).

## Relación con el estándar

Modifica cómo se aplica el [ADR-0001](0001-interfaz-mobile-first.md): el móvil sigue siendo el dispositivo principal, pero con la interfaz de escritorio de OpenXava, no con una interfaz móvil. Cumple el estándar 04 (OpenXava edición libre, sin otros frameworks de interfaz).
