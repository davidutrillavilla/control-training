# Control Training

Aplicación web para controlar los entrenamientos del gimnasio y la evolución del estado físico (el cuerpo) de David.

## Datos del proyecto

- Tecnología: **Java + OpenXava**, proyecto **Maven**.
- IDE: IntelliJ IDEA (carpeta `.idea/`).
- Repositorio git en `main`, con remoto `origin` en GitHub (`davidutrillavilla/control-training`). Solo se sube cuando David lo pide.
- Paquete raíz: **`org.dutrilla.controltraining`**.
- **OpenXava 8.0.2** (usa `jakarta.*`, no `javax.*`) con **Java 17**.
  - Spring Boot 4.1.2 viene con OpenXava.
  - Lombok, PostgreSQL y Liquibase van en las versiones que gestiona Spring Boot.
  - El código fuente va en UTF-8.
- Compilar: `JAVA_HOME` apuntando a `C:\Users\David\.jdks\openjdk-17.0.2` (no hay `JAVA_HOME` global) y `mvn package`. Arranca desde la clase `org.dutrilla.controltraining.run.Application`. Se abre en http://localhost:8081/ControlTraining (puerto fijado en `application.properties`, porque el 8080 lo ocupa un Apache).
- Base de datos: **PostgreSQL** local (`localhost:5432/postgres`, la misma base que GestHogarOX_2.0), esquema `dutrilla_training`. Usuario y contraseña por las variables de entorno `SPRING_DATASOURCE_USERNAME` y `SPRING_DATASOURCE_PASSWORD` (en la configuración de ejecución de IntelliJ), nunca en el repositorio.
- Modelo de datos: módulo `entrenamiento` con `Cardio`, `Superior`, `Inferior` (como mucho uno de cada por fecha: `FechaUnicaValidator` y restricción única de Liquibase) y `DiaEntrenamiento`, clase transitoria sin tabla: consulta por fecha que carga solas las secciones de ese día. Módulo `cuerpo` con `EstadoFisico` (peso con un decimal, tiempo de cardio en horas con dos decimales, pesos de ejercicios y abdominales enteros; uno por fecha) y `TableroMando`, clase transitoria con tres gráficos de líneas (`@Chart`) de la evolución de EstadoFisico por fecha. Lo siguiente lo marca David.

## Estructura

Por **módulos de dominio**, como pide el [estándar 03](docs/estandares/03-arquitectura.md#organización-del-código). Toma como referencia el proyecto `C:\Users\David\maven\GestHogarOX_2.0`.

- `org.dutrilla.controltraining`:
  - `shared/`: configuración común.
  - `run/`: arranque con el servidor embebido.
  - `entrenamiento/` y `cuerpo/`: los módulos. Cada uno tiene `modelo`, `acciones`, `dto`, `service`, `dao`, `util`, `calculadores` y `validadores`. `api` e `integration` se añadirán si hacen falta.
- **Librería común: dependencia `com.dutrilla:LibreriaGeneral:3.0`**, paquete **`com.libreriaGeneral`**. El proyecto no lleva copia propia, a diferencia de GestHogarOX_2.0.
  - Contiene `OXServiceAction`, `UtilDao`, `ViewUtil`, etc.
  - El código fuente está en `C:\Users\David\maven\LibreriaGeneral_2.0`. Los cambios se hacen allí, se instalan con `mvn install` y luego se recompila control-training.
  - La 2.0 (`maven\LibreriaGeneral`) es la de OpenXava 7: no sirve aquí.
  - Los servicios devuelven **`Respuesta`** (`Respuesta.ok(x)` / `Respuesta.error(msg)`) en lugar de JAX-RS `Response`.
  - Los errores se lanzan con **`ValidationErrorException`** (`com.libreriaGeneral.util.exception`).
  - Lo pendiente frente al estándar está en el `README.md` de la librería.
- Recursos:
  - `db/changelog` (Liquibase, ADR-0003): `db.changelog-master.xml` y un fichero por cambio en `changes/`
  - `i18n`
  - `xava`
  - `META-INF`
- Web: `webapp/` con `META-INF`, `WEB-INF`, `naviox` y `xava/images`, `xava/style`.
- Tests en `src/test/java/org/dutrilla/controltraining`.
- Las carpetas vacías llevan un `.gitkeep` para que git las guarde. Se borra cuando la carpeta tenga contenido.

## Estándares

El proyecto sigue el **estándar común de aplicaciones de gestión web** copiado en [`docs/estandares/`](docs/estandares/README.md). El original está en Google Drive (`Mi unidad\CLAUDE\estandares`).

- Antes de generar código o documentos, consulta el apartado que aplique: [principios](docs/estandares/01-principios.md), [diseño](docs/estandares/02-diseno-ux.md), [arquitectura](docs/estandares/03-arquitectura.md), [tecnologías](docs/estandares/04-tecnologias.md), [seguridad](docs/estandares/05-seguridad-cumplimiento.md), [calidad](docs/estandares/06-calidad-pruebas.md), [DevOps](docs/estandares/07-devops-operacion.md) y el [checklist de proyecto nuevo](docs/estandares/checklist-proyecto-nuevo.md).
- Las desviaciones del estándar se documentan en un ADR en `docs/adr/`, con la [plantilla](docs/estandares/adr/0000-plantilla.md). Qué se aplica y qué no lo decide David.
- ADR aceptados que cambian el estándar en este proyecto:
  - [ADR-0001](docs/adr/0001-interfaz-mobile-first.md): interfaz **mobile-first**. Cada pantalla se revisa en el móvil (360 px) antes de darla por terminada.
  - [ADR-0002](docs/adr/0002-movil-en-modo-escritorio.md): en el móvil se usa el modo "sitio de escritorio" del navegador, porque OpenXava libre no tiene interfaz móvil.
  - [ADR-0003](docs/adr/0003-liquibase-en-lugar-de-flyway.md): las tablas las construye **Liquibase** (no Flyway). Cada entidad nueva o campo nuevo lleva su changeSet en el mismo paso.
- Identidad visual «Verde energía» ([estándar 08](docs/estandares/08-identidad-visual.md)): tokens `--ct-...` en `xava/style/custom.css`, fuentes en `xava/fonts/`, sin pestañas de módulos en la barra superior.
- `docs/estandares/` es una copia: no se edita aquí. Los cambios se hacen en el original.

## Cómo trabajamos

- **David marca los pasos.** Él da las instrucciones una a una; Claude no se adelanta ni elige tecnologías, estructura o funcionalidades por su cuenta.
- **Por partes y con supervisión.** Cada paso: explicarlo, hacerlo cuando David lo aprueba, enseñar el resultado y preguntar antes de seguir. Nunca desarrollar varias cosas de golpe.
- **Idioma:** hablar siempre con David en español, también en los resúmenes largos.
- **Nivel:** David domina Java. Explica lo nuevo (OpenXava, sus anotaciones y convenciones), no los conceptos básicos de programación.
- **Versiones:** no inventes números de versión. Consúltalos en Maven Central o en la documentación oficial de OpenXava.
- **Repartir las tareas:** Claude prepara comandos, comprueba el entorno y revisa resultados. Las licencias, los inicios de sesión, las acciones en consolas web y las decisiones son de David.
- **Privacidad:** no pidas ni muestres contraseñas ni claves. Los archivos con secretos van en `.gitignore` y no se leen.
- **Lógica en funciones puras con sus pruebas** cuando haya cálculos (por ejemplo, progresión de pesos o medidas corporales).

## Git

- Cada etapa o mejora se hace en su propia rama y se fusiona en `main` cuando funciona.
- Commits intermedios en la rama, uno por paso probado.
- Solo se hace commit o se sube a un remoto cuando David lo pide.

## Aprendizajes para skills

De este proyecto saldrán skills reutilizables para futuros proyectos web con Java y OpenXava.

- Anota en `docs/aprendizajes.md` cada aprendizaje según aparezca: preparación del entorno, estructura, patrones de OpenXava, metodología, errores y su solución, despliegue.
- Al cerrar cada etapa, convertimos esas notas en skills, que David revisa antes de darlas por buenas.
- Las skills se guardan en Google Drive, en `Mi unidad\CLAUDE`, a través de Google Drive para escritorio (el conector de Drive solo ve lo que crea él mismo).
