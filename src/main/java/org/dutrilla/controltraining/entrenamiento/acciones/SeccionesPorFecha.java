package org.dutrilla.controltraining.entrenamiento.acciones;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.dutrilla.controltraining.entrenamiento.modelo.Cardio;
import org.dutrilla.controltraining.entrenamiento.modelo.Inferior;
import org.dutrilla.controltraining.entrenamiento.modelo.Superior;
import org.openxava.jpa.XPersistence;
import org.openxava.view.View;

/**
 * Carga en la vista del día de entrenamiento el Cardio, Superior e Inferior de una fecha.
 * Lo usan {@link CargarSeccionesPorFechaAction} (al cambiar la fecha) y
 * {@link IniciarConsultaDiaAction} (al abrir la consulta, con la fecha de hoy).
 */
final class SeccionesPorFecha {

    private SeccionesPorFecha() {
    }

    /**
     * Si hay un registro de esa fecha lo carga en su sección; si no hay ninguno, o hay más
     * de uno, deja la sección vacía.
     *
     * @return las secciones con más de un registro en esa fecha (para avisar)
     */
    static List<String> cargar(View vistaDia, LocalDate fecha) throws Exception {
        List<String> repetidas = new ArrayList<>();
        cargar(vistaDia, "cardio", Cardio.class, fecha, repetidas);
        cargar(vistaDia, "superior", Superior.class, fecha, repetidas);
        cargar(vistaDia, "inferior", Inferior.class, fecha, repetidas);
        return repetidas;
    }

    private static void cargar(View vistaDia, String seccion, Class<?> tipo, LocalDate fecha,
            List<String> repetidas) throws Exception {
        View vistaSeccion = vistaDia.getSubview(seccion);
        List<String> ids = fecha == null ? List.of() : idsConFecha(tipo, fecha);
        if (ids.size() == 1) {
            vistaSeccion.setValue("id", ids.get(0));
            vistaSeccion.findObject();
        } else {
            vistaSeccion.clear();
            if (ids.size() > 1) {
                repetidas.add(tipo.getSimpleName());
            }
        }
    }

    private static List<String> idsConFecha(Class<?> tipo, LocalDate fecha) {
        return XPersistence.getManager()
                .createQuery("select e.id from " + tipo.getSimpleName() + " e where e.fecha = :fecha",
                        String.class)
                .setParameter("fecha", fecha)
                .getResultList();
    }
}
