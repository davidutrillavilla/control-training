package libreriaGeneral.util;

import lombok.Getter;

/**
 * Resultado de una llamada a un servicio: un código de estado y el contenido.
 * <p>
 * Sustituye a {@code jakarta.ws.rs.core.Response}, que OpenXava 8 ya no incluye.
 * Mantiene la misma idea: {@code Respuesta.ok(gasto)} en lugar de {@code Response.ok(gasto).build()}.
 */
@Getter
public final class Respuesta {

    public static final int OK = 200;

    public static final int ERROR_VALIDACION = 400;

    private final int status;

    /** El objeto devuelto si ha ido bien, o el mensaje de error si no. */
    private final Object entity;

    private Respuesta(int status, Object entity) {

        this.status = status;
        this.entity = entity;
    }

    public static Respuesta ok(Object entity) {

        return new Respuesta(OK, entity);
    }

    public static Respuesta error(String mensaje) {

        return error(mensaje, ERROR_VALIDACION);
    }

    public static Respuesta error(String mensaje, int status) {

        return new Respuesta(status, mensaje);
    }

    public boolean isOk() {

        return status == OK;
    }
}
