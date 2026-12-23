# Checklist de proyecto nuevo

Pasos para arrancar una aplicación de gestión web siguiendo el estándar común. Marca cada paso al completarlo.

## 1. Definición

- [ ] Documento de alcance aprobado: objetivo, usuarios, módulos de la primera versión y fuera de alcance.
- [ ] Normativa aplicable identificada y anotada.
- [ ] Categoría ENS de la información confirmada (Media como mínimo).
- [ ] Registro de actividades de tratamiento y, si procede, evaluación de impacto (EIPD).
- [ ] Integraciones necesarias con la AGE y con otras aplicaciones de Gestión 400.
- [ ] KPIs y objetivos de rendimiento acordados.

## 2. Repositorio y base técnica

- [ ] Repositorio creado a partir de la plantilla corporativa de OpenXava, con `main` protegida.
- [ ] `README.md` y `CLAUDE.md` completados (el `CLAUDE.md` enlaza a este estándar).
- [ ] Dependencia de `g400-core` en la versión vigente (tema visual, seguridad, multi-entidad).
- [ ] Estructura de módulos y paquetes (`modelo`, `service`, `acciones`, `api`…) creada; tests de ArchUnit activos.
- [ ] Docker Compose para desarrollo local (PostgreSQL y Keycloak).
- [ ] Generación automática del esquema desactivada fuera de local; primera migración Flyway con las tablas comunes.
- [ ] Build que genera el WAR y la imagen Docker.

## 3. CI/CD y entornos

- [ ] Pipeline con compilación, formato, tests (incluidos los de módulos OpenXava), SonarQube y análisis de seguridad.
- [ ] WAR e imagen Docker generados y publicados en cada integración en `main`.
- [ ] Entornos de desarrollo y pruebas creados y desplegando de forma automática.
- [ ] Secretos configurados en el gestor del entorno.
- [ ] Logs, métricas y alertas conectados.

## 4. Diseño

- [ ] Pantallas definidas con los patrones del estándar (listado, ficha, asistente, lotes, panel) y su traducción a vistas de OpenXava.
- [ ] Revisión de accesibilidad del diseño antes de desarrollar.
- [ ] Textos validados por el área funcional.

## 5. Desarrollo

- [ ] Backlog en historias de usuario con criterios de aceptación.
- [ ] Primer ADR del proyecto con las decisiones que se apartan del estándar (si las hay).
- [ ] Definición de terminado aplicada a cada historia.
- [ ] Test de aislamiento entre entidades en cada módulo.
- [ ] Cada servicio con su clase `…ServiceTest`, y la comprobación automática activa en CI.

## 6. Puesta en producción

- [ ] Prueba de intrusión superada.
- [ ] Pruebas de rendimiento con volúmenes reales.
- [ ] Migración de datos ensayada en preproducción, con conciliación de totales.
- [ ] *Runbook*, manual de usuario y notas de versión publicados.
- [ ] Copias de seguridad configuradas y restauración probada.
- [ ] Declaración de accesibilidad publicada (si hay acceso ciudadano).
- [ ] Plan de vuelta atrás probado y aprobación de negocio registrada.
