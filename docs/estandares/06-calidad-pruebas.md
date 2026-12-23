# 06 · Calidad y pruebas

Gestión 400 está certificada en ISO 9001 e ISO 33000 (evaluación de procesos). Este documento concreta cómo se garantiza la calidad del software.

## Convenciones de código

| Regla | Nivel |
|---|---|
| Código (clases, métodos, variables) en inglés para lo técnico y en castellano para los conceptos de negocio: `ReciboService.anular()` | Recomendado |
| Formato automático: Spotless (Java), comprobado en CI | Obligatorio |
| Reglas de estilo: Checkstyle con la configuración compartida | Obligatorio |
| Anotaciones de vista de OpenXava agrupadas y ordenadas igual en todas las entidades (datos, relaciones, vista) | Recomendado |
| Métodos cortos y con un único propósito; sin código comentado ni `TODO` sin incidencia asociada | Recomendado |
| Commits con formato *Conventional Commits*: `feat(recibos): anular recibos en bloque` | Obligatorio |
| Mensajes de commit y *pull request* en castellano | Recomendado |

## Pirámide de pruebas

| Tipo | Herramienta | Qué cubre | Objetivo |
|---|---|---|---|
| Unitarias | JUnit + AssertJ | Clases `util` y lógica de servicios que no accede a datos | Cobertura ≥ 80 % en `util` |
| Integración | JUnit + Testcontainers | Servicios con sus DAO contra la base de datos real, migraciones Flyway, API REST, integraciones simuladas | Todos los métodos públicos de los servicios; cobertura ≥ 80 % en `service` y `dao` |
| Módulos OpenXava | `ModuleTestBase` de OpenXava | Altas, búsquedas, validaciones y acciones de cada módulo | Un test por módulo como mínimo |
| Arquitectura | ArchUnit | Reglas del [flujo de una acción](03-arquitectura.md#flujo-de-una-acción): toda acción extiende `OXServiceAction`; `acciones` y `api` solo usan `dto` y `service`; solo los servicios usan `dao` y `util`; los paquetes `dao` y `util` solo contienen `enum` con una constante `INSTANCE` y sin campos mutables; ninguna clase de `modelo` usa `@Formula` | Siempre en CI |
| Extremo a extremo | Playwright | Flujos críticos completos en el navegador | Los 10–20 flujos más usados |
| Accesibilidad | axe (con Playwright) | WCAG 2.1 AA | Sin errores críticos |
| Rendimiento | Gatling o k6 | Pantallas y procesos con más carga | Antes de cada versión mayor |

Reglas específicas:

- **Cada servicio tiene su test JUnit.** **Obligatorio.** Por cada clase de `service` existe una clase de test con el mismo nombre y el sufijo `Test`, en el mismo paquete dentro de `src/test/java` (`ReciboService` → `ReciboServiceTest`).
  - Cubre **todos los métodos públicos** del servicio, con al menos un caso correcto y los casos de error relevantes (permisos, estados no válidos, datos incompletos).
  - Es un test de integración contra la base de datos real (ver la regla siguiente).
  - Un servicio nuevo o un método público nuevo no se integra sin su test. Un test de `g400-core` comprueba en CI que todo servicio tiene su clase `…Test`.
- **Servicios y DAO `enum`:** como los DAO son instancias únicas que no se sustituyen por simulaciones, los servicios se prueban sobre todo con **tests de integración** contra la base de datos real (Testcontainers), con datos de prueba cargados en cada test. Las integraciones externas sí se simulan.
- **Cálculos regulados** (liquidaciones, recargos, intereses, nóminas): tests con casos reales validados por el área funcional, citando la norma.
- **Aislamiento entre entidades:** test obligatorio por módulo que comprueba que una entidad no accede a datos de otra.
- **Errores corregidos:** cada error de producción añade un test que lo reproduce.
- **Datos de prueba:** generados o anonimizados, versionados con el código.

## Revisión de código

- Todo cambio entra por *pull request* con al menos **una aprobación**; dos en el núcleo común y en seguridad.
- La revisión comprueba: que cumple el estándar, que tiene tests, que no expone datos personales y que la documentación está al día.
- La IA (Claude Code, `/code-review`) puede hacer una primera revisión, pero no sustituye la aprobación humana.

## Puertas de calidad en CI

Un *pull request* no se puede integrar si falla cualquiera de estas comprobaciones:

1. Compilación y formato.
2. Tests unitarios, de integración y de arquitectura, incluida la comprobación de que cada servicio tiene su test.
3. SonarQube: sin problemas nuevos de severidad alta, cobertura del código nuevo ≥ 80 %.
4. Análisis de dependencias sin vulnerabilidades críticas o altas.
5. Pruebas de accesibilidad de las pantallas modificadas.

## Definición de terminado

Una historia de usuario está terminada cuando:

- [ ] Cumple los criterios de aceptación y ha sido validada por el área funcional.
- [ ] Cada servicio nuevo o modificado tiene su clase `…ServiceTest` con todos sus métodos públicos cubiertos.
- [ ] Tiene tests automáticos y pasa todas las puertas de calidad.
- [ ] Respeta los patrones de pantalla y la identidad visual.
- [ ] Registra auditoría si modifica datos y comprueba permisos en el servidor.
- [ ] Las acciones extienden `OXServiceAction<Dto>`, solo rellenan el DTO en `setUp()` y toda la lógica está en el servicio, apoyado en DAO y `util` (ambos `enum` con `INSTANCE`).
- [ ] Las entidades no tienen propiedades calculadas con `@Formula`.
- [ ] Los DTO usan `@SuperBuilder` o, si no es posible, constructor tradicional (revisado en el *pull request*).
- [ ] Los textos están en los ficheros `i18n`.
- [ ] La API está documentada en OpenAPI.
- [ ] El manual de usuario y las notas de versión están actualizados.
- [ ] Está desplegada y probada en el entorno de pruebas.

## Documentación de cada proyecto

| Documento | Ubicación |
|---|---|
| `README.md`: instalar, arrancar, probar, desplegar | Raíz del repositorio |
| `CLAUDE.md`: convenciones del proyecto y enlace a este estándar | Raíz del repositorio |
| Decisiones de arquitectura (ADR) | `docs/adr/` |
| Documentación de la API | Generada (OpenAPI) y publicada en cada entorno |
| *Runbook* de operación | `docs/runbook.md` |
| Manual de usuario | Junto a la aplicación, actualizado en cada versión |
| Notas de versión | `CHANGELOG.md`, generado desde los commits |
