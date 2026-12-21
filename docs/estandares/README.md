# Estándar común de aplicaciones de gestión web · Gestión 400

**Versión 0.2 · Borrador para revisión · Noviembre 2026**

Este estándar define las características que comparten todas las aplicaciones de gestión web de Gestión 400 (tributos, nómina, contabilidad, padrón, expedientes…). Sirve para tres cosas:

1. **Arrancar proyectos nuevos** sin volver a decidir lo que ya está decidido.
2. **Revisar** que una aplicación cumple lo acordado antes de entregarla.
3. **Dar contexto a la IA**: se puede referenciar desde el `CLAUDE.md` de cada proyecto para que Claude genere código y documentos que sigan estas reglas.

## Documentos

| # | Documento | Qué define |
|---|---|---|
| 01 | [Principios](01-principios.md) | Las reglas generales que guían todas las decisiones |
| 02 | [Diseño y experiencia de usuario](02-diseno-ux.md) | Identidad visual aplicada a la aplicación, pantallas tipo, formularios, tablas, accesibilidad |
| 03 | [Arquitectura](03-arquitectura.md) | Aplicación OpenXava por módulos, reparto de la lógica, núcleo común, multi-entidad, API, integraciones |
| 04 | [Tecnologías](04-tecnologias.md) | Stack de referencia: OpenXava, Java, PostgreSQL / Db2, Keycloak, librerías |
| 05 | [Seguridad y cumplimiento](05-seguridad-cumplimiento.md) | ENS, RGPD, autenticación, permisos, trazabilidad |
| 06 | [Calidad y pruebas](06-calidad-pruebas.md) | Convenciones de código, tests, revisiones, definición de terminado |
| 07 | [DevOps y operación](07-devops-operacion.md) | Git, CI/CD, entornos, despliegue, monitorización |
| — | [Checklist de proyecto nuevo](checklist-proyecto-nuevo.md) | Pasos para arrancar una aplicación con este estándar |
| — | [Plantilla de ADR](adr/0000-plantilla.md) | Cómo documentar una decisión de arquitectura |

## Cómo se usa

- **Obligatorio / Recomendado / Opcional:** cada regla indica su nivel. Lo obligatorio solo se salta con un ADR aprobado que explique por qué.
- **Desviaciones:** si un proyecto necesita apartarse del estándar, se documenta en un ADR dentro del propio proyecto (`docs/adr/`).
- **Cambios en el estándar:** se proponen por *pull request* sobre esta carpeta y se aprueban en la reunión técnica. Cada cambio sube la versión.

## Fuentes

- Manual de identidad visual v1.0 (`specs/Identidad visual/contexto/Gestion400_Identidad_Visual.pdf`).
- Filosofía de empresa v1.1 (`specs/empresa/contexto/Gestion400_Filosofia_Empresa.pdf`): valores, certificaciones (ENS Medio, ISO 9001, 14001, 27001, 33000) y tipos de proyecto.

## Decisiones tomadas

| Tema | Decisión | Dónde |
|---|---|---|
| Framework de aplicación e interfaz | **OpenXava, edición libre**, base de todas las aplicaciones | [04](04-tecnologias.md#openxava) |
| Base de datos | **PostgreSQL** por defecto; **Db2** cuando lo exija la plataforma IBM existente | [04](04-tecnologias.md#persistencia) |
| Proveedor de identidad | **Keycloak** (OIDC), con Cl@ve y certificado digital para ciudadanos | [05](05-seguridad-cumplimiento.md#autenticación) |
| APIs REST | **Dentro de la aplicación OpenXava** | [03](03-arquitectura.md#api-rest) |
| Despliegue | **Docker** en el SaaS y **WAR en Tomcat** cuando el cliente lo exija | [07](07-devops-operacion.md#despliegue) |

## Pendiente de validar

Por usar la edición libre de OpenXava, algunas piezas las implementa `g400-core` y hay que comprobarlas con una **prueba de concepto** antes del primer proyecto (ver [04](04-tecnologias.md#prueba-de-concepto-antes-del-primer-proyecto)):

| Tema | Propuesta |
|---|---|
| Inicio de sesión y permisos | Filtro OIDC de Keycloak que crea la sesión de OpenXava y traduce roles a permisos por módulo y acción |
| Multi-entidad | Filtro de Hibernate y condición base en los listados, aplicados por `g400-core` |
| Tecnología de la API | JAX-RS (Jersey) en el mismo despliegue |
| Base de datos | Flyway funcionando igual en PostgreSQL y Db2 |
