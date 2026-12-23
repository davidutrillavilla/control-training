package org.dutrilla.controltraining.entrenamiento.acciones;

import java.time.LocalDate;

import org.openxava.actions.ViewBaseAction;

/**
 * Al abrir la consulta de Día de entrenamiento: pone la fecha de hoy y carga sus secciones.
 */
public class IniciarConsultaDiaAction extends ViewBaseAction {

    @Override
    public void execute() throws Exception {
        LocalDate hoy = LocalDate.now();
        getView().setValue("fecha", hoy);
        for (String seccion : SeccionesPorFecha.cargar(getView(), hoy)) {
            addWarning("varios_registros_misma_fecha", seccion);
        }
    }
}
