# Control Training

Aplicación web para controlar los entrenamientos del gimnasio y la evolución del estado físico (el cuerpo) de David.

## Datos del proyecto

- Tecnología: **Java + OpenXava**, proyecto **Maven**.
- IDE: IntelliJ IDEA (carpeta `.idea/`).
- Repositorio git en `main`, todavía sin remoto.
- Aún por decidir (lo marca David): versión de OpenXava, paquete Java, base de datos y modelo de datos.

## Estándares

El proyecto sigue el **estándar común de aplicaciones de gestión web** copiado en [`docs/estandares/`](docs/estandares/README.md). El original está en Google Drive (`Mi unidad\CLAUDE\estandares`).

- Antes de generar código o documentos, consulta el apartado que aplique: [principios](docs/estandares/01-principios.md), [diseño](docs/estandares/02-diseno-ux.md), [arquitectura](docs/estandares/03-arquitectura.md), [tecnologías](docs/estandares/04-tecnologias.md), [seguridad](docs/estandares/05-seguridad-cumplimiento.md), [calidad](docs/estandares/06-calidad-pruebas.md), [DevOps](docs/estandares/07-devops-operacion.md) y el [checklist de proyecto nuevo](docs/estandares/checklist-proyecto-nuevo.md).
- Las desviaciones del estándar se documentan en un ADR en `docs/adr/`, con la [plantilla](docs/estandares/adr/0000-plantilla.md). Qué se aplica y qué no lo decide David.
- ADR aceptados que cambian el estándar en este proyecto:
  - [ADR-0001](docs/adr/0001-interfaz-mobile-first.md): interfaz **mobile-first**. Cada pantalla se revisa en el móvil (360 px) antes de darla por terminada.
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
