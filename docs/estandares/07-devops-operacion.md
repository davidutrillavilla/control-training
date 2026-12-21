# 07 · DevOps y operación

## Repositorios y ramas

| Regla | Nivel |
|---|---|
| Un repositorio por aplicación (proyecto Maven de OpenXava) | Recomendado |
| Librería compartida `g400-core` en su propio repositorio, versionada y publicada en el repositorio interno de artefactos Maven | Obligatorio |
| Rama `main` protegida: solo se integra por *pull request* aprobado con CI en verde | Obligatorio |
| Ramas cortas por tarea: `feat/…`, `fix/…`, `chore/…` | Obligatorio |
| Versiones con *Semantic Versioning* y etiqueta Git (`v1.4.0`) | Obligatorio |
| Ramas de mantenimiento (`release/1.4`) solo para versiones en producción que reciben correcciones | Recomendado |

## Integración y entrega continua

```
push / PR ──► Compilar ──► Formato y estilo ──► Tests ──► SonarQube ──► Análisis de seguridad
                                                                             │
main ──► WAR + imagen Docker firmada ──► Despliegue a DESARROLLO ──► Tests E2E ┘
etiqueta vX.Y.Z ──► PRUEBAS ──► (aprobación) ──► PREPRODUCCIÓN ──► (aprobación) ──► PRODUCCIÓN
```

- Herramienta: GitHub Actions o GitLab CI, según el alojamiento de repositorios de la empresa.
- Cada versión produce **dos artefactos del mismo build**: el WAR y la imagen Docker que lo contiene. Ninguno se recompila para producción.
- Los pasos a pruebas, preproducción y producción requieren aprobación manual registrada.

## Entornos

| Entorno | Uso | Datos |
|---|---|---|
| Local | Desarrollo | Generados (Docker Compose con base de datos y Keycloak) |
| Desarrollo | Integración continua de `main` | Generados |
| Pruebas | Validación funcional por el área de negocio | Anonimizados |
| Preproducción | Ensayo final, igual que producción | Anonimizados |
| Producción | Uso real por las entidades | Reales |

La configuración de cada entorno va en variables de entorno o en el gestor de secretos, nunca dentro de la imagen.

## Despliegue

Se admiten **dos formas de despliegue**, con el mismo código y la misma versión:

| Modalidad | Cuándo | Qué se entrega |
|---|---|---|
| **Contenedor Docker** | SaaS de Gestión 400 (nube o CPD propio) y clientes con plataforma de contenedores | Imagen con Tomcat y la aplicación; orquestada con Docker Compose o Kubernetes según tamaño |
| **WAR en Tomcat** | Clientes que lo exijan en su propio servidor de aplicaciones | WAR, configuración de ejemplo y versión de Tomcat y Java soportadas |

En ambos casos se entrega el *runbook* de instalación y actualización.

Reglas:

- La configuración (base de datos, Keycloak, integraciones) se lee siempre de variables de entorno o de un fichero externo, nunca de dentro del WAR, para que el mismo artefacto sirva en todos los entornos.
- La versión de Tomcat y Java de la imagen es la misma que se certifica para el despliegue WAR.
- Imágenes basadas en una imagen base corporativa mínima, sin ejecutar como `root`.
- Migraciones de base de datos automáticas al arrancar (Flyway), compatibles con la versión anterior para poder volver atrás.
- Despliegues sin parada cuando haya varias instancias; ventana de mantenimiento comunicada cuando no.
- Plan de vuelta atrás documentado y probado en preproducción.

## Observabilidad

| Señal | Herramienta | Contenido |
|---|---|---|
| Logs | Logback en JSON → sistema centralizado (Loki, Elastic o el del cliente) | Identificador de petición, entidad, usuario (sin datos personales) |
| Métricas | Micrometer → Prometheus + Grafana | Tiempos de respuesta, errores, procesos por lotes, uso de recursos |
| Trazas | OpenTelemetry | Recorrido de cada petición entre la aplicación, la base de datos y las integraciones |
| Salud | Endpoint `/api/health` de `g400-core` | Comprobación de base de datos, Keycloak y servicios externos |
| Alertas | Grafana / Alertmanager | Caída del servicio, errores elevados, procesos fallidos, certificados próximos a caducar |

## Copias de seguridad y continuidad

- Copia completa diaria y registro continuo de transacciones de la base de datos.
- Retención mínima de 30 días, o la que fije la entidad.
- Restauración de prueba al menos cada trimestre, con resultado documentado.
- Objetivos orientativos: RPO ≤ 24 h, RTO ≤ 8 h (a concretar con cada cliente según su categoría ENS).

## Mantenimiento

- Actualización de dependencias automatizada (Dependabot o Renovate), revisada cada semana.
- Parches de seguridad críticos desplegados en menos de 7 días.
- Revisión semestral del stack frente a este estándar.
- Gestión de incidencias con niveles de severidad y tiempos de respuesta acordados en el contrato de cada entidad.
