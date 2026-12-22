# ADR-0003: Liquibase en lugar de Flyway para construir las tablas

- **Estado:** Aceptada
- **Fecha:** 22/12/2026
- **Autores:** David
- **Aprobada por:** David (22/12/2026)

## Contexto

El estándar (03 · Datos y 04 · Stack) pide Flyway, con migraciones en `src/main/resources/db/migration`, para versionar el esquema de la base de datos fuera del entorno local.

David decide usar **Liquibase**, como ya hace en GestHogarOX_2.0, para llevar la construcción de las tablas en PostgreSQL.

Al cambiarlo se vio además que la dependencia de Flyway que había en el `pom.xml` no hacía nada. En Spring Boot 4, la ejecución automática de cada herramienta está en un módulo aparte (`spring-boot-flyway`, `spring-boot-liquibase`), y no estaba.

## Decisión

- Las tablas las construye **Liquibase** al arrancar la aplicación, con el módulo `org.springframework.boot:spring-boot-liquibase` 4.1.2. Este módulo trae `liquibase-core` 5.0.4, la versión que gestiona Spring Boot.
- Los cambios están en `src/main/resources/db/changelog/`:
  - `db.changelog-master.xml` incluye los ficheros de `changes/`.
  - Cada cambio va en un fichero nuevo con número correlativo (`001-entrenamiento.xml`, `002-...`).
  - Un cambio ya aplicado no se modifica nunca: para corregirlo se añade otro.
- Las tablas van en el esquema `dutrilla_training` (`schemaName` en cada cambio). Las tablas de control de Liquibase (`databasechangelog`, `databasechangeloglock`) quedan en el esquema por defecto (`public`).
- Cada cambio comprueba antes si la tabla ya existe y, si es así, se marca como aplicado sin tocarla (`MARK_RAN`). Así sirve también para la base de desarrollo, donde Hibernate pudo crearla antes.
- Se quita Flyway del `pom.xml`.

## Alternativas consideradas

| Alternativa | A favor | En contra |
|---|---|---|
| Liquibase (elegida) | Mismo sistema que GestHogarOX_2.0; cambios en XML independientes de la base de datos (sirven para HSQLDB y PostgreSQL) | Se aparta del estándar; Liquibase 5 tiene licencia FSL (*Functional Source License*), que permite el uso propio pero no ofrecerlo como servicio competidor |
| Flyway (estándar) | Lo pide el estándar; migraciones en SQL simple | SQL escrito para cada base de datos; distinto de lo que David usa en GestHogarOX_2.0 |

## Consecuencias

- **Ganamos:** el esquema queda versionado en git y se aplica solo al arrancar, igual en desarrollo (HSQLDB) que en PostgreSQL.
- **Riesgos:**
  - Hibernate sigue con `schema-generation = update` en `persistence.xml`. Así crea las tablas propias de OpenXava (usuarios, módulos…), pero también podría crear o cambiar columnas que no estén en el changelog. Hay que añadir cada campo nuevo de una entidad a un changeSet en el mismo paso. Cuando se pase a PostgreSQL definitivo, se decidirá si las tablas de OpenXava también pasan a Liquibase y Hibernate se queda en `validate` o `none`.
  - Licencia FSL de Liquibase 5: sin problema para una aplicación personal.
- **Para aplicarla:** al crear o cambiar una entidad, en el mismo paso se añade su changeSet.

## Relación con el estándar

Se aparta del estándar 03 (Datos) y 04 (Stack), que piden Flyway. El objetivo del estándar, un esquema versionado y aplicado automáticamente, se cumple igual.
