# 03 · Arquitectura

## Estilo de arquitectura

**Aplicación OpenXava dirigida por el modelo, organizada en módulos por dominio.** **Obligatorio.**

OpenXava genera la interfaz de usuario (listados, fichas, filtros, acciones) a partir de las entidades JPA anotadas. Por eso, en estas aplicaciones **el modelo de dominio es el centro de todo**: las entidades definen los datos, las reglas de validación y, mediante anotaciones, cómo se muestran.

- Cada aplicación es un único despliegue, dividido internamente en **módulos por dominio** (p. ej. `terceros`, `recibos`, `liquidaciones`, `recaudacion`).
- **Toda la lógica de negocio vive en servicios.** Las acciones de la interfaz solo recogen datos de la vista en un DTO y llaman al servicio (ver [Flujo de una acción](#flujo-de-una-acción)).
- Los módulos se relacionan a través de sus entidades y servicios públicos; un módulo no modifica directamente los datos internos de otro.

**Por qué:** OpenXava reduce mucho el código de interfaz en aplicaciones de formularios y listados, que es la mayor parte de una aplicación de gestión municipal. Gestión 400 es además partner de OpenXava.

## Vista general

```
  Navegador ──► ┌──────────────────────────────────────────────────────┐
                │  Aplicación OpenXava (Tomcat)                        │
  Otros     ──► │  ┌───────────────┐   ┌───────────────────────────┐   │
  sistemas      │  │ Interfaz      │   │ API REST (/api/v1)        │   │
  (REST)        │  │ generada por  │   │ para AGE, portales y      │   │
                │  │ OpenXava      │   │ otras apps de G400        │   │
                │  └──────┬────────┘   └────────────┬──────────────┘   │
                │         │  Acciones                │ Recursos REST   │
                │  ┌──────▼──────────────────────────▼──────────────┐  │
                │  │ DTO · Servicios · DAO · util · Entidades JPA   │  │
                │  └──────┬─────────────────────────────────────────┘  │
                │  ┌──────▼─────────────────────────────────────────┐  │
                │  │ Núcleo común g400-core (seguridad, auditoría,  │  │
                │  │ multi-entidad, documentos, validadores…)       │  │
                │  └────────────────────────────────────────────────┘  │
                └───┬───────────────┬──────────────┬─────────────┬─────┘
                    │               │              │             │
              PostgreSQL / Db2  Documentos     Keycloak      Integraciones
                                                (OIDC)       AGE / Red SARA
```

## Organización del código

```
es.gestion400.<aplicacion>
├── shared/                     Configuración común de la aplicación
├── <modulo>/
│   ├── modelo/                 Entidades JPA con anotaciones de OpenXava
│   ├── acciones/               Acciones de OpenXava: extienden OXServiceAction<Dto>, sin lógica de negocio
│   ├── dto/                    Objetos de transferencia entre acciones / API y servicios
│   ├── service/                Servicios: toda la lógica de negocio y los procesos
│   ├── dao/                    Acceso a datos (consultas y persistencia) usado por los servicios
│   ├── util/                   Utilidades del módulo sin estado (cálculos auxiliares, formatos, conversiones)
│   ├── calculadores/           Calculadores de OpenXava para valores por defecto
│   ├── validadores/            Validadores propios del módulo
│   ├── api/                    Recursos REST del módulo
│   └── integration/            Clientes de servicios externos (AGE, bancos…)
src/main/resources/
├── xava/                       Configuración de OpenXava (aplicación, módulos, estilos)
├── i18n/                       Etiquetas y mensajes por idioma
└── db/migration/               Migraciones de base de datos (Flyway)
```

### Flujo de una acción

Todas las acciones siguen el mismo flujo. **Obligatorio.**

```
 Vista OpenXava ──► Acción (extiende OXServiceAction<Dto>)
                     │ setUp(): lee los datos de la vista y rellena el DTO
                     ▼
                    DTO ──► Servicio ──► DAO (acceso a datos)
                                     └─► Clases util (cálculos y apoyo)
                     ▲
 Vista OpenXava ◄── Acción: muestra el resultado o los errores
```

1. La acción **extiende `OXServiceAction<Dto>`**, clase base de la librería común (ver [Núcleo común](#núcleo-común-g400-core)).
2. En **`setUp()`** la acción captura los datos de la vista (campos, registro seleccionado, filas marcadas) y los introduce en el DTO. Es lo único que hace la acción con los datos.
3. El DTO se pasa en la llamada al **servicio**, que realiza **todos los procesos**: validaciones de negocio, cálculos, cambios en base de datos, llamadas a integraciones.
4. El servicio se apoya en **DAO** para leer y guardar datos y en **clases `util`** para cálculos y operaciones auxiliares.
5. La acción recibe el resultado y lo muestra en la vista (mensajes, refresco de datos, navegación).
6. Cada servicio tiene su **test JUnit** (`ReciboService` → `ReciboServiceTest`) que cubre todos sus métodos públicos (ver [06](06-calidad-pruebas.md#pirámide-de-pruebas)).

### Reglas de reparto de la lógica

| Dónde | Qué va | Qué no va |
|---|---|---|
| **Entidad** (`modelo`) | Datos, relaciones, validaciones de formato de un solo registro, anotaciones de vista | Reglas de negocio, consultas, llamadas a servicios externos, **propiedades calculadas con `@Formula`** |
| **Acción** (`acciones`) | Extender `OXServiceAction<Dto>`; en `setUp()` pasar datos de la vista al DTO; llamar al servicio; mostrar el resultado | Cualquier lógica de negocio, acceso a DAO, consultas JPA, integraciones |
| **DTO** (`dto`) | Datos de entrada y salida de una operación, sin comportamiento; construidos con `@SuperBuilder` o, si no es posible, con constructor tradicional | Lógica, referencias a la vista de OpenXava |
| **Servicio** (`service`) | Toda la lógica de negocio: reglas, cálculos regulados, procesos, transacciones, permisos, auditoría | Código de interfaz o dependencias de la vista de OpenXava |
| **DAO** (`dao`) | `enum` con instancia única `INSTANCE`: consultas y persistencia (JPA/JPQL, SQL nativo aislado) | Reglas de negocio, estado |
| **Util** (`util`) | `enum` con instancia única `INSTANCE`: funciones de apoyo reutilizables por los servicios | Acceso a datos, estado, reglas que dependan del contexto |
| **Recurso REST** (`api`) | Convertir el JSON al mismo DTO y llamar al mismo servicio | Reglas de negocio, entidades JPA expuestas tal cual |

**Dependencias permitidas:** `acciones` → `dto`, `service` · `api` → `dto`, `service` · `service` → `dto`, `dao`, `util`, `integration`, `modelo` · `dao` → `modelo`. Ninguna otra.

Así, la misma operación se ejecuta igual desde la pantalla y desde la API, y los servicios se pueden probar sin la interfaz. Las reglas se comprueban con tests de ArchUnit (ver [06](06-calidad-pruebas.md#pirámide-de-pruebas)).

### DTO

Los DTO se anotan con **`@SuperBuilder` de Lombok** siempre que sea posible. **Obligatorio.**

```java
@Getter
@SuperBuilder
public class AnularReciboDto {
    private final Long reciboId;
    private final String motivo;
}

AnularReciboDto dto = AnularReciboDto.builder()
        .reciboId(id)
        .motivo(motivo)
        .build();
```

- `@SuperBuilder` (y no `@Builder`) permite que los DTO hereden unos de otros: por ejemplo, un `ConsultaPaginadaDto` común con página y tamaño del que extienden los DTO de búsqueda. Para que funcione, **todas las clases de la jerarquía** deben llevar `@SuperBuilder`.
- **Si no es posible**, el DTO usa **constructor tradicional** con todos los campos. Casos típicos:
  - El DTO extiende una clase que no lleva `@SuperBuilder` y no se puede modificar (de OpenXava, de otra librería).
  - Una librería o *framework* exige un constructor concreto para crear el objeto.
- Campos `private final` y solo *getters* (`@Getter`): el DTO no cambia después de construirse.
- DTO usados en la API REST: se añade `@Jacksonized` para que Jackson pueda crear el objeto a partir del JSON con el mismo *builder*.
- Sin lógica: como mucho, validaciones de formato con anotaciones de Bean Validation.

### Sin propiedades calculadas `@Formula` en el modelo

En las clases de `modelo` **nunca** se usan propiedades calculadas anotadas con `@Formula`. **Obligatorio.**

**Por qué:** `@Formula` mete SQL dentro de la entidad. Ese SQL se ejecuta en cada carga del registro (también en listados), queda fuera de los servicios y los DAO, depende del motor de base de datos (PostgreSQL o Db2) y no se puede probar ni auditar como el resto de la lógica.

Si un dato derivado es necesario:

| Caso | Solución |
|---|---|
| Valor que debe quedar registrado (importe total, estado resultante) | El **servicio** lo calcula y lo guarda como columna normal al crear o modificar el registro |
| Valor que solo se consulta (totales, contadores, saldos) | El **DAO** lo obtiene con una consulta y el servicio lo devuelve en el DTO |
| Cálculo auxiliar reutilizable | Método de una clase **`util`** llamado desde el servicio |

### Clases `util` y DAO: `enum` de instancia única

Las clases `util` y los DAO se implementan como **`enum` con una única constante `INSTANCE`**. **Obligatorio.**

```java
@Slf4j
public enum FechaUtil {
    INSTANCE;

    public boolean esDiaHabil(LocalDate fecha) { … }
}

public enum ReciboDao {
    INSTANCE;

    public Recibo buscarPorId(Long id) { … }
}
```

Se usan siempre a través de la instancia: `FechaUtil.INSTANCE.esDiaHabil(fecha)`, `ReciboDao.INSTANCE.buscarPorId(id)`.

Reglas:

- **Nombres:** sufijo `Util` o `Dao` y nombre en *PascalCase* (`ReciboDao`, `ImporteUtil`). Una clase por entidad principal en los DAO.
- **Sin estado mutable:** ningún campo que cambie entre llamadas. La instancia es única para toda la aplicación y la comparten todos los usuarios y entidades a la vez.
- **El `EntityManager` se obtiene en cada llamada** (`XPersistence.getManager()`), nunca se guarda en un campo del `enum`. Así cada operación usa la transacción y el contexto de la petición en curso.
- **Sin dependencias de la vista** ni del usuario conectado guardadas en la instancia: lo que se necesite (entidad, ejercicio, usuario) llega como parámetro o desde el contexto de `g400-core`.
- **Reutilización:** un `enum` no puede heredar de otra clase. El código común de los DAO se ofrece en `g400-core` como **interfaz con métodos por defecto** (`G400Dao<T>`) que cada DAO implementa, o como métodos estáticos de apoyo.

### Ejemplo ilustrativo

La firma exacta de `OXServiceAction` la define la librería común; el ejemplo solo muestra el reparto de responsabilidades.

```java
// acciones/AnularReciboAction.java: sin lógica de negocio
public class AnularReciboAction extends OXServiceAction<AnularReciboDto> {

    @Override
    protected void setUp() {
        dto = AnularReciboDto.builder()
                .reciboId((Long) getView().getValue("id"))
                .motivo((String) getView().getValue("motivoAnulacion"))
                .build();
    }
    // La clase base llama al servicio con el DTO y muestra el resultado
}

// service/ReciboService.java: toda la lógica
public class ReciboService {

    public ResultadoDto anular(AnularReciboDto dto) {
        Recibo recibo = ReciboDao.INSTANCE.buscarPorId(dto.getReciboId());
        // comprobar permisos, estado y plazos; registrar auditoría…
        if (!FechaUtil.INSTANCE.esDiaHabil(LocalDate.now())) { … }
        recibo.setEstado(EstadoRecibo.ANULADO);
        ReciboDao.INSTANCE.guardar(recibo);
        return ResultadoDto.ok("Recibo anulado");
    }
}

// dao/ReciboDao.java: solo acceso a datos
public enum ReciboDao implements G400Dao<Recibo> {
    INSTANCE;

    public Recibo buscarPorId(Long id) {
        return XPersistence.getManager().find(Recibo.class, id);
    }
}
```

## Núcleo común (`g400-core`)

Librería interna versionada que todas las aplicaciones incluyen. Con la edición libre de OpenXava, lo que XavaPro daría resuelto (usuarios, permisos, varias organizaciones) se implementa aquí una sola vez.

| Componente | Qué hace |
|---|---|
| **`OXServiceAction<Dto>`** | Clase base obligatoria de todas las acciones: ciclo `setUp()` → llamada al servicio con el DTO → presentación del resultado y de los errores en la vista |
| **Entidad base** | Superclase con identificador, entidad, columnas de auditoría y versión para todas las entidades de negocio |
| **`G400Dao<T>`** | Interfaz con métodos por defecto para las operaciones comunes de acceso a datos (buscar, guardar, paginar) con el filtro de entidad aplicado; la implementan los DAO `enum` |
| **Multi-entidad y ejercicio** | Resuelve la entidad y el ejercicio del usuario, filtra los datos automáticamente y rellena la entidad al crear registros |
| **Seguridad** | Integración con Keycloak (OIDC), roles y permisos por módulo y acción, por entidad |
| **Auditoría** | Registro automático de quién cambió qué y cuándo |
| **Gestión documental** | Subida, versionado y consulta de documentos y justificantes |
| **Numeración** | Contadores por entidad y ejercicio sin huecos (expedientes, recibos, asientos) |
| **Informes** | Plantillas PDF y Excel corporativas |
| **Procesos en segundo plano** | Ejecución de procesos largos fuera de la petición web, con progreso e informe |
| **Terceros** | Acceso al registro único de terceros |
| **Validadores** | NIF/NIE/CIF, IBAN, referencia catastral, códigos INE |
| **API** | Formato común de errores, paginación, autenticación de la API y documentación OpenAPI |
| **Tema visual** | Estilos de OpenXava con los tokens del manual de identidad |

## Multi-entidad y multi-ejercicio

- **Modelo:** una base de datos compartida con columna `entidad_id` en todas las tablas de negocio. **Recomendado.** Una base de datos por entidad solo cuando el cliente lo exija contractualmente.
- El filtro por entidad lo aplica el núcleo común (filtro de Hibernate y condición base en los listados de OpenXava), nunca a mano en cada módulo.
- Los datos que dependen del ejercicio llevan `ejercicio` en la clave. Cierre y apertura de ejercicio son procesos explícitos y auditados.
- Cada módulo tiene un test que comprueba que una entidad no ve los datos de otra.
- **Pendiente de validar:** la forma exacta de aplicar el filtro en OpenXava libre se confirma con una prueba de concepto y un ADR antes del primer proyecto.

## API REST

Las APIs viven **dentro de la propia aplicación OpenXava**, en el paquete `api` de cada módulo, y reutilizan las entidades y servicios.

| Regla | Nivel |
|---|---|
| REST con JSON, documentada con OpenAPI 3 | Obligatorio |
| Versionado en la URL: `/api/v1/...` | Obligatorio |
| Recursos en plural y en castellano: `/api/v1/recibos/{id}` | Recomendado |
| DTO propios; nunca se serializan las entidades JPA directamente | Obligatorio |
| Paginación estándar: `?page=0&size=50&sort=fecha,desc` | Obligatorio |
| Errores con formato RFC 9457 (*Problem Details*) más código de incidencia | Obligatorio |
| Autenticación con token de Keycloak (OAuth 2.0, *client credentials* entre sistemas) | Obligatorio |
| Fechas en ISO 8601; importes como decimal (nunca `float`) | Obligatorio |

La tecnología concreta de la API (JAX-RS o servlets) se fija en [04 · Tecnologías](04-tecnologias.md#api-rest).

## Datos

- **Migraciones versionadas** con Flyway. La generación automática del esquema de OpenXava/Hibernate solo se permite en local; en el resto de entornos está desactivada.
- **Importes:** `NUMERIC(15,2)` en base de datos y `BigDecimal` en Java.
- **Borrado lógico** (`fecha_baja`, `motivo_baja`) en datos con relevancia administrativa.
- **Columnas de auditoría** en todas las tablas, heredadas de la entidad base: `creado_por`, `creado_en`, `modificado_por`, `modificado_en`, `version`.
- **Histórico** de cambios en datos sensibles (domicilios, cuentas bancarias, titularidades) con Hibernate Envers o tablas de historial.
- **Migración de datos** de otros sistemas: scripts versionados y repetibles, con informe de registros rechazados y conciliación de totales.

## Integraciones

| Tipo | Patrón |
|---|---|
| Servicios de la AGE vía Red SARA (AEAT, Catastro, DGT, INE, TGSS, Notific@, SIR…) | Cliente por servicio en `integration`, con tiempos de espera, reintentos y registro de cada llamada |
| Otras aplicaciones de Gestión 400 | Su API REST; nunca acceso directo a sus tablas |
| Ficheros de intercambio (cuaderno bancario, padrones, AEAT) | Generadores y lectores en un módulo `intercambio`, con validación y log |
| Firma electrónica | Servicio común de firma (@firma, Cl@ve Firma o plataforma del cliente) |

Toda integración externa es configurable por entidad y se puede simular en los entornos de prueba.

## Procesos por lotes

- Se ejecutan en segundo plano mediante el componente del núcleo común, nunca dentro de la petición de una acción de OpenXava.
- La acción solo lanza el proceso y muestra su estado.
- Reanudables tras un fallo, con informe final de registros correctos, avisos y errores.
- Planificables por entidad (p. ej. generación nocturna de remesas).

## Rendimiento orientativo

| Indicador | Objetivo |
|---|---|
| Respuesta de listados y fichas | < 1 s en el 95 % de las peticiones |
| Respuesta de la API | < 500 ms en el 95 % de las peticiones |
| Proceso por lotes de 100.000 registros | < 15 min |
| Disponibilidad en horario laboral | 99,5 % |
