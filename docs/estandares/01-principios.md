# 01 · Principios

Estos principios están por encima de cualquier decisión técnica concreta. Cuando dos reglas del estándar choquen, se resuelve aplicando estos principios en el orden en que aparecen.

## 1. Cumplimiento normativo por diseño

Las aplicaciones gestionan servicios públicos. La normativa (Ley 39/2015 y 40/2015, RGPD y LOPDGDD, ENS, ordenanzas fiscales, directrices del INE…) es un requisito funcional más, no una revisión al final.

- Cada requisito legal que afecte a una funcionalidad se anota en la historia de usuario.
- Los cálculos regulados (liquidaciones, recargos, nóminas) tienen tests que citan la norma en la que se basan.

## 2. Seguridad y trazabilidad

Gestión 400 está certificada en ENS Medio e ISO 27001. Toda aplicación debe garantizar confidencialidad, integridad, disponibilidad, autenticidad y trazabilidad de la información.

- Toda operación que cambia datos queda registrada: quién, cuándo, desde dónde y qué cambió.
- Nada se borra físicamente si tiene relevancia administrativa: se anula o se da de baja con fecha y motivo.

## 3. El dato es único

Cada dato tiene una única fuente de verdad (un tercero, un empleado, un inmueble). Las aplicaciones se integran entre sí consultando esa fuente, no copiando datos.

## 4. Pensado para el tramitador

Los usuarios principales son empleados públicos que repiten tareas muchas veces al día. Se prioriza:

- Rapidez: pocos clics, atajos de teclado, búsquedas que encuentran a la primera.
- Claridad: lenguaje administrativo correcto, sin jerga técnica.
- Seguridad al operar: avisos antes de acciones irreversibles y posibilidad de deshacer cuando la norma lo permite.

## 5. Multi-entidad desde el principio

Una misma instalación puede dar servicio a varias entidades (ayuntamientos de una diputación, consorcios) y a varios ejercicios. Esto se diseña desde el primer día; añadirlo después es muy caro.

## 6. Estándar antes que a medida

Se usa la misma arquitectura, las mismas librerías y los mismos componentes en todas las aplicaciones. Lo específico de un cliente se resuelve con configuración o con módulos de extensión, no con ramas de código distintas.

## 7. Accesible y en las lenguas oficiales

Cumplimiento de accesibilidad (RD 1112/2018, WCAG 2.1 AA) y preparación para varios idiomas (castellano, valenciano, catalán, gallego, euskera) aunque la primera versión salga solo en castellano.

## 8. Automatizar lo repetible

Compilación, pruebas, análisis de calidad y despliegues se ejecutan de forma automática. Lo que se hace a mano se documenta en un *runbook*.

## 9. Documentar las decisiones

Toda decisión técnica relevante queda escrita en un ADR: qué se decidió, por qué y qué alternativas se descartaron.
