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
- `mvn compile` falla con "generated-sources\annotations does not exist" si el proyecto aún no tiene ninguna clase Java. Desaparece en cuanto hay una.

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
