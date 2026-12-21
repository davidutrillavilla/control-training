# 05 · Seguridad y cumplimiento

Gestión 400 está certificada en **ENS Medio**, **ISO 27001**, **ISO 9001**, **ISO 14001** e **ISO 33000**, y es Punto de Presencia en Red SARA. Las aplicaciones deben ayudar a mantener esas certificaciones y permitir a las entidades cumplir las suyas.

## Esquema Nacional de Seguridad (ENS)

Toda aplicación se diseña para categoría **Media** como mínimo.

| Medida | Cómo se cumple | Nivel |
|---|---|---|
| Identificación y autenticación | OIDC centralizado, doble factor para administradores | Obligatorio |
| Control de acceso | Roles y permisos por entidad, mínimo privilegio | Obligatorio |
| Registro de actividad | Auditoría de accesos y cambios, conservada según la política de la entidad | Obligatorio |
| Protección de las comunicaciones | TLS 1.2 o superior en todas las conexiones | Obligatorio |
| Protección de la información | Cifrado de datos sensibles en reposo | Obligatorio |
| Copias de seguridad | Diarias, probadas con restauraciones periódicas | Obligatorio |
| Gestión de vulnerabilidades | Análisis de dependencias e imágenes en cada compilación | Obligatorio |

## Autenticación

**Keycloak** es el proveedor de identidad (OpenID Connect) de todas las aplicaciones. Como se usa la edición libre de OpenXava, la integración (inicio de sesión, sesión de usuario y permisos) la resuelve `g400-core` (ver [04](04-tecnologias.md#identidad-keycloak)). Se configura con:

- **Empleados públicos:** usuario de la entidad (federado con su directorio LDAP / Active Directory cuando exista) y doble factor para perfiles administradores.
- **Ciudadanos** (portales): **Cl@ve** y **certificado digital**.
- Sesiones con caducidad por inactividad (30 min por defecto, configurable por entidad).
- Nunca se guardan contraseñas en las aplicaciones de negocio.

## Autorización

- Permisos definidos por **módulo y acción de OpenXava** y por **operación de la API** (`recibos:anular`), agrupados en roles de Keycloak.
- Los permisos se asignan **por entidad**: un usuario puede ser administrador en un ayuntamiento y consultor en otro.
- Comprobación en el servidor en todos los casos: ocultar una acción en la pantalla no basta. Los servicios comprueban el permiso tanto si los llama una acción como la API.
- Segregación de funciones en operaciones críticas (quien prepara una remesa no es quien la aprueba), configurable por entidad.

## Protección de datos (RGPD y LOPDGDD)

| Regla | Nivel |
|---|---|
| Registro de actividades de tratamiento por aplicación | Obligatorio |
| Minimización: solo se piden y guardan los datos necesarios | Obligatorio |
| Datos personales nunca en logs, URLs ni mensajes de error | Obligatorio |
| Datos de prueba anonimizados; nunca copias de producción sin anonimizar | Obligatorio |
| Plazos de conservación configurables y proceso de bloqueo y supresión | Obligatorio |
| Registro de accesos a datos especialmente protegidos (salud, padrón…) | Obligatorio |
| Exportación de datos de una persona para atender derechos de acceso | Recomendado |
| Evaluación de impacto (EIPD) cuando el tratamiento lo requiera | Obligatorio |

## Desarrollo seguro

- Revisión de OWASP Top 10 y OWASP ASVS nivel 2 en el diseño de cada módulo.
- Consultas siempre parametrizadas; validación de toda entrada en el servidor (entidades, servicios y API).
- Cabeceras de seguridad: CSP, HSTS, `X-Content-Type-Options`, `X-Frame-Options`, `Referrer-Policy`.
- Protección CSRF y CORS restringido a los orígenes de la aplicación.
- Versión de OpenXava al día: los avisos de seguridad de OpenXava, Tomcat e Hibernate se revisan en cada actualización.
- Secretos solo en el gestor de secretos del entorno (variables de entorno, Vault o equivalente), nunca en el repositorio.
- Subida de ficheros: tipo y tamaño validados, análisis antivirus y almacenamiento fuera de la carpeta web.
- Análisis automático en CI: SonarQube, dependencias (OWASP Dependency-Check o equivalente) e imágenes de contenedor.
- Prueba de intrusión antes de la primera puesta en producción y tras cambios importantes.

## Trazabilidad

Cada operación que modifica datos registra:

| Campo | Ejemplo |
|---|---|
| Usuario y entidad | `jperez` · Ayuntamiento de Onda |
| Fecha y hora (UTC) | `2026-11-13T09:15:22Z` |
| Operación | `recibos:anular` |
| Objeto afectado | Recibo 2026/000123 |
| Valores anteriores y nuevos | Estado: Pendiente → Anulado |
| Origen | IP y aplicación |
| Identificador de petición | Para cruzarlo con los logs técnicos |

El registro de auditoría no se puede modificar desde la aplicación y se conserva según la política de cada entidad.

## Cumplimiento normativo funcional

- Ley 39/2015 (procedimiento administrativo) y 40/2015 (régimen jurídico): registro, notificaciones electrónicas, expediente electrónico y archivo.
- Esquema Nacional de Interoperabilidad (ENI): formatos de documento y expediente electrónico, metadatos.
- Accesibilidad: RD 1112/2018 (ver [02](02-diseno-ux.md#accesibilidad)).
- Normativa sectorial de cada producto (LGT y ordenanzas fiscales, directrices del INE para padrón, ICAL para contabilidad, etc.), documentada en el análisis de cada módulo.
