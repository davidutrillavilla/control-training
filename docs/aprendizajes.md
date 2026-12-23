# Aprendizajes del proyecto Control Training

Notas que se van tomando mientras se desarrolla la aplicación (Java + OpenXava + Maven). Al cerrar cada etapa se convierten en skills reutilizables.

---

## 1. Preparar el entorno

*Skill candidata: arrancar proyecto web Java con OpenXava*

---

## 2. Crear el proyecto OpenXava

---

## 3. Patrones de OpenXava

### Pasar de OpenXava 7 a OpenXava 8

- OpenXava 8 requiere Java 17 y usa **Jakarta EE**. Hay que cambiar los `import javax.persistence`, `javax.transaction`, `javax.servlet`… por `jakarta.*`.
- **OpenXava 7 traía Jersey (JAX-RS) y JAXB; OpenXava 8 no.** El código que usaba `javax.ws.rs.core.Response` o `javax.xml.bind.ValidationException` deja de compilar al pasar a `jakarta`. Antes de dar por hecho que una librería viene con OpenXava, compruébalo con `mvn dependency:tree`. JAXB aparece, pero solo en el ámbito `runtime`, así que no sirve para compilar.
- En la librería común se sustituyeron por clases propias, sin añadir dependencias: `Respuesta` y `ValidationErrorException`.
- OpenXava 8 arranca con **Spring Boot**, desde una clase `Application` que extiende `OpenXavaApplication`. `AppServer.run()` ya no existe.
- La plantilla oficial del `pom.xml` está en el arquetipo `org.openxava:openxava-archetype` de Maven Central (`archetype-resources/pom.xml`).
- Para Lombok, PostgreSQL y Flyway, usa las versiones que gestiona el Spring Boot que trae OpenXava (`spring-boot-dependencies`).
- `mvn compile` falla con "generated-sources\annotations does not exist" si el proyecto aún no tiene ninguna clase Java. Desaparece en cuanto hay una. Con los tests pasa lo mismo ("generated-test-sources\test-annotations"). Mientras no haya ninguno, empaqueta con `mvn package -Dmaven.test.skip=true`.

### Arrancar la aplicación

- La configuración mínima sale de la plantilla oficial:
  - `application.properties`
  - `META-INF/persistence.xml`
  - `xava.properties`
  - `naviox.properties`
  - `naviox-users.properties`
  - `xava/application.xml`
  - `webapp/META-INF/context.xml`
  - `naviox/welcome.jsp`
- El nombre de la aplicación en `application.xml` (`ControlTraining`) debe coincidir con:
  - la fuente de datos de `persistence.xml` (`jdbc/ControlTrainingDS`);
  - los ficheros i18n (`ControlTraining-labels_es.properties`).
  - Mejor sin guiones: por eso no se usa el `artifactId` `control-training`.
- **Los DTD de OpenXava** (`xava/dtds`) se copian a `src/main/resources` en la fase `package`, después de empaquetar los recursos. En un proyecto recién creado el primer WAR sale sin ellos y falla con "JAR entry xava/dtds/application.dtd not found". Se arregla volviendo a empaquetar. Se suben a git, como en la plantilla.
- Arrancar: `java -jar target/control-training.war`. Si el 8080 está ocupado, añadir `--server.port=8081`. En este PC el 8080 lo usa un Apache (`httpd`).
- **OpenXava libre no tiene interfaz para móviles.** Con un navegador de móvil, la pantalla de inicio de sesión muestra "La interfaz de usuario para móviles sólo está disponible en XavaPro". La página de bienvenida sí se ve. Afecta al ADR-0001 (mobile-first).

---

## 4. Metodología de trabajo

*Viene de family-events; se amplía con lo que aparezca aquí.*

- **Pasos pequeños y supervisados.** Proponer un paso, explicarlo, hacerlo con aprobación, enseñar el resultado y preguntar antes de seguir.
- **Repartir las tareas.** Claude prepara comandos, comprueba el entorno y revisa resultados. Las licencias, los inicios de sesión y las decisiones son de la persona.
- **Anotar los aprendizajes mientras se trabaja**, no al final, y convertirlos en skills al cerrar cada etapa.
- **Commits intermedios en la rama de la etapa**, uno por paso probado.
- **Hablar siempre en el idioma de la persona**, también en los resúmenes largos.
- **Leer archivos propios de Drive sin Google Drive para escritorio.** El conector de Drive no ve carpetas creadas a mano. Alternativa: abrir la carpeta en el navegador integrado de Claude (con la sesión de Google iniciada), abrir cada `.md` en el visor y pulsar el botón `<>` para ver el Markdown original; así se copia exacto, con tablas y enlaces.
- **CLAUDE.md en la raíz del proyecto** con los datos del proyecto, la forma de trabajar y la regla de anotar aprendizajes. Claude lo lee automáticamente.

### Estilos en OpenXava 8

- El aspecto se controla con **variables CSS** (`--accent-color`, `--module-header-background`, `--messages-color`…), definidas en `base.css` y `light.css` del jar (`META-INF/resources/xava/style/`). Para cambiar el tema basta con redefinirlas en `xava/style/custom.css`, sin copiar estilos de OpenXava.
- `custom.css` se sirve con `?ox=8.0.2`: el navegador lo guarda en caché y no ve los cambios. Recargar con Ctrl+F5.
- **Fuentes propias en `xava/fonts/`, no en `xava/style/`.** OpenXava atiende `/xava/style/*` con su `CSSServlet`, que solo entrega `.css`: un `.woff2` ahí sale con 200 pero vacío ("Failed to decode downloaded font"). En `xava/fonts/` las sirve Tomcat con su tipo `font/woff2`.
- Solo tema claro: `styleCSS=light.css` y `themes=` vacío en `xava.properties` (sin temas desaparece el selector).

### Pasar de la HSQLDB de la plantilla a PostgreSQL

- La plantilla arranca una HSQLDB embebida (`DBServer.start()` en `Application`, puerto 1666, carpeta `data/`). DBeaver conectado a PostgreSQL no ve esas tablas.
- Para PostgreSQL: URL y driver en `application.properties`, quitar `DBServer.start()`, y usuario y contraseña por variables de entorno (`SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`): Spring Boot las lee solo, sin escribirlas en ningún fichero.
- Liquibase crea el esquema y las tablas propias; Hibernate (`update`) crea las de OpenXava en el mismo esquema.
- **Orden del menú lateral:** NaviOX lo ordena siempre por orden alfabético de la etiqueta (`Modules$ModuleComparator`). Declarar los módulos en `application.xml` en otro orden no lo cambia, y `fixModulesOnTopMenu` solo afecta a las pestañas de arriba. Se cambia con CSS: `#modules_list_core { display: flex; flex-direction: column; }` y `order: -1` en el enlace que va primero (`a[href*="/m/DiaEntrenamiento?"]`).
- La política de seguridad (CSP) de OpenXava bloquea los `<style>` añadidos desde la consola del navegador: para probar CSS hay que cambiar `custom.css` de verdad.
- **Probar el ancho de móvil:** el modo móvil del navegador envía un user-agent de teléfono y OpenXava responde "solo en XavaPro". Para ver el diseño estrecho, cargar la página en un `<iframe>` de 375 px desde otra página de la propia aplicación (conserva el user-agent de escritorio).
- En la pantalla de inicio de sesión, `#sign_in_box input[type=...]` gana a una regla con solo `#id`: para cambiar un campo concreto, usar `#sign_in_box #id`.
- **Filtrar la lupa de una referencia por un valor de la ficha:** `@SearchListCondition("${fecha} = cast(${this.fecha} as LocalDate)")`. OpenXava sustituye `${this.x}` por el valor de la vista; si no es un número lo pone como texto entre comillas (`'2026-12-22'`), y Hibernate 7 no compara una fecha con texto: hay que convertirlo con `cast(... as LocalDate)`.
- **`@OnChange` no salta con el valor por defecto:** al pulsar "Nuevo", OpenXava pone la fecha de hoy pero no lanza el `@OnChange` de la fecha. Para hacer algo también en ese momento, se sobrescribe la acción `new` en un controlador con el mismo nombre que la entidad (`controllers.xml`, `<extends controller="Typical"/>`), con una clase que extienda `NewAction`.
- Una referencia con `@ReadOnly` deja de tener lupa y todos sus campos quedan en gris, pero los valores que pone una acción en la vista sí se graban.
- **Pantalla de consulta sin tabla:** una clase sin `@Entity` (transitoria) con un módulo en `application.xml` que usa `<mode-controller name="Void"/>` (sin lista) y un controlador propio con una acción `on-init="true"`. En una clase transitoria las referencias necesitan `@ManyToOne`, aunque no se cree ninguna tabla; sin ella OpenXava dice que `@ReferenceView` "no es aplicable".
- Abrir una acción por URL (`?action=...`) justo después de iniciar sesión puede fallar en OpenXava 8.0.2 (`actionsForPermalink` nulo): para probar, pulsar el botón.
