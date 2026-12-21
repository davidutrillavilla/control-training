# 04 · Tecnologías

Stack de referencia para las aplicaciones de gestión web. Las versiones concretas se fijan en la plantilla de proyecto y se revisan dos veces al año.

**Política de versiones:** siempre versiones con soporte activo. Java, solo versiones LTS. La versión de Java es la LTS más reciente que soporte oficialmente la versión de OpenXava en uso. Una dependencia que deja de tener soporte se actualiza en el trimestre siguiente.

## Resumen

| Capa | Tecnología | Nivel |
|---|---|---|
| Framework de aplicación e interfaz | **OpenXava** (edición libre, LGPL) | Obligatorio |
| Lenguaje | Java LTS soportado por OpenXava (mínimo Java 17) | Obligatorio |
| Persistencia | JPA con Hibernate (incluido en OpenXava) | Obligatorio |
| Migraciones | Flyway | Obligatorio |
| Base de datos | **PostgreSQL** por defecto · **Db2** cuando lo exija la plataforma IBM existente | Obligatorio |
| Servidor | Tomcat (embebido en la imagen Docker o externo con WAR) | Obligatorio |
| Identidad | **Keycloak** (OpenID Connect) | Obligatorio |
| API REST | Dentro de la app OpenXava (ver [API REST](#api-rest)) | Obligatorio |
| Construcción | Maven | Obligatorio |
| Empaquetado | Imagen Docker y WAR desde el mismo build | Obligatorio |

## OpenXava

- **Edición libre.** Lo que en XavaPro viene incluido (gestión de usuarios y permisos, varias organizaciones) se resuelve en el núcleo común `g400-core` con Keycloak (ver [03](03-arquitectura.md#núcleo-común-g400-core)).
- **Interfaz generada desde las entidades.** Las vistas se definen con anotaciones (`@View`, `@Tab`, `@ReferenceView`, `@CollectionView`…) en lugar de escribir pantallas a mano.
- **Personalización visual** solo mediante el tema de estilos de `g400-core`. No se modifican ficheros internos de OpenXava.
- **Acciones:** todas extienden `OXServiceAction<Dto>` de la librería común y no contienen lógica de negocio (ver [03](03-arquitectura.md#flujo-de-una-acción)).
- **Editores propios** se crean solo cuando ningún elemento estándar sirve, y si son reutilizables se suben a `g400-core`.
- **Actualizaciones:** se sigue la versión estable de OpenXava; cada salto de versión mayor se prueba primero en una rama con todos los tests.

## Persistencia

PostgreSQL es la base de datos por defecto. Db2 se usa cuando la aplicación tenga que convivir con datos de una plataforma IBM existente.

Para que la aplicación funcione en ambas:

- Solo SQL estándar y JPQL; el SQL específico de un motor se aísla en `integration` o en repositorios concretos y se documenta.
- Los tests de integración se ejecutan contra el motor real con Testcontainers (PostgreSQL siempre; Db2 en los proyectos que lo usen).
- Nombres de tablas y columnas en minúsculas, *snake_case* y en castellano: `recibo`, `fecha_emision`.
- La generación automática del esquema de OpenXava solo en local; en el resto de entornos, Flyway.

## Librerías de uso común

| Necesidad | Librería | Notas |
|---|---|---|
| Código repetitivo | Lombok, permitido en todas las clases | Ver [Lombok](#lombok). En DTO, `@SuperBuilder` obligatorio ([03 · DTO](03-arquitectura.md#dto)) |
| Validación | Jakarta Bean Validation + validadores de OpenXava | Validadores propios para NIF, IBAN, etc. en `g400-core` |
| Auditoría de cambios | Hibernate Envers | Solo en entidades con datos sensibles |
| Informes PDF | JasperReports | Plantillas con la identidad corporativa |
| Excel | Apache POI | Exportaciones especiales (los listados ya exportan con OpenXava) |
| Procesos en segundo plano | Componente de `g400-core` | Planificación con Quartz si hace falta |
| Clientes HTTP | `java.net.http.HttpClient` | Con tiempos de espera configurados siempre |
| JSON | Jackson | Configuración común en `g400-core` |
| Logs | SLF4J + Logback, formato JSON en servidores; logger declarado con `@Slf4j` de Lombok | Nunca datos personales en claro |
| Métricas | Micrometer | Ver [07](07-devops-operacion.md) |

### Lombok

Lombok está permitido en **todas las clases** (entidades, acciones, DTO, servicios, DAO, `util`) para evitar código repetitivo.

| Uso | Anotación | Nivel |
|---|---|---|
| Logger en cualquier clase que escriba logs | `@Slf4j` (nunca `LoggerFactory.getLogger(...)` a mano) | Obligatorio |
| DTO | `@SuperBuilder` + `@Getter` (y `@Jacksonized` en la API) | Obligatorio |
| Entidades JPA | `@Getter` y `@Setter` | Recomendado |
| Entidades JPA | Evitar `@Data`, `@EqualsAndHashCode` y `@ToString` sin excluir las relaciones: pueden cargar relaciones perezosas o entrar en bucles con relaciones bidireccionales | Recomendado |
| Resto de clases | Cualquier anotación estable de Lombok | Permitido |

Las anotaciones experimentales de Lombok (paquete `lombok.experimental`, salvo `@SuperBuilder`) solo con ADR. La configuración común (`lombok.config`) se incluye en la plantilla de proyecto.

**Prohibido:** propiedades calculadas con `@Formula` en las entidades (ver [03](03-arquitectura.md#sin-propiedades-calculadas-formula-en-el-modelo)), `float` o `double` para importes, fechas con `java.util.Date` (usar `java.time`), lógica de negocio en acciones o recursos REST, consultas construidas concatenando texto.

## API REST

Las APIs se publican dentro de la aplicación OpenXava, en el paquete `api` de cada módulo.

- **Propuesta:** JAX-RS (Jersey) montado en una ruta propia (`/api/*`) del mismo despliegue, con documentación OpenAPI generada desde el código.
- Autenticación por token de Keycloak, comprobada por un filtro de `g400-core`.
- Los recursos convierten el JSON en el mismo DTO que usan las acciones y llaman al mismo servicio; nunca a acciones de OpenXava ni a DAO.
- **Pendiente de validar** con la prueba de concepto: convivencia de Jersey con la versión de OpenXava en uso y gestión de transacciones JPA compartida.

## Identidad: Keycloak

- Un *realm* por instalación, con clientes para la interfaz web y para la API.
- La aplicación OpenXava se protege con un filtro OIDC en `g400-core` que crea la sesión de usuario de OpenXava a partir del token.
- Roles de Keycloak traducidos a permisos por módulo y acción en `g400-core`.
- **Pendiente de validar** con la prueba de concepto: la integración del inicio de sesión de Keycloak con la gestión de usuarios de OpenXava libre.

## Herramientas de desarrollo

| Herramienta | Uso |
|---|---|
| Eclipse o IntelliJ IDEA | Editor (configuración compartida en `.editorconfig`) |
| Git | Control de versiones |
| Docker Desktop o Podman | PostgreSQL y Keycloak en local |
| SonarQube | Análisis de calidad y seguridad |
| Claude Code | Asistente de desarrollo, con `CLAUDE.md` que referencia este estándar |

## Prueba de concepto antes del primer proyecto

Antes de aplicar el estándar en un proyecto real, se construye una aplicación mínima que demuestre:

1. Inicio de sesión con Keycloak y permisos por módulo.
2. Filtro multi-entidad automático en listados, fichas y API.
3. API REST con JAX-RS en el mismo despliegue, con token y OpenAPI.
4. Flyway con PostgreSQL y con Db2.
5. Tema visual corporativo aplicado.
6. Generación de imagen Docker y de WAR desde el mismo build.

El resultado se recoge en ADR y, si algo no encaja, se ajusta este estándar.

## Lo que no se usa sin ADR

- Otros frameworks de interfaz (Angular, React…) en las aplicaciones de gestión.
- Modificaciones del código interno de OpenXava.
- Bases de datos NoSQL como almacén principal.
- Librerías sin mantenimiento en el último año o con licencia incompatible.
- Servicios en la nube que guarden datos fuera del Espacio Económico Europeo.
