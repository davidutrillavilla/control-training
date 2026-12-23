package org.dutrilla.controltraining.entrenamiento.acciones;

import java.time.LocalDate;

import org.openxava.actions.OnChangePropertyBaseAction;

/**
 * Al cambiar la fecha del día de entrenamiento, carga en cada sección el registro de Cardio,
 * Superior e Inferior de esa fecha ({@link SeccionesPorFecha}).
 *
 * <p>Si no hay registro de esa fecha, la sección queda vacía. Si hay más de uno, también queda
 * vacía y se avisa: no debería pasar, porque {@code FechaUnicaValidator} y una restricción
 * única en la base de datos impiden dos registros del mismo tipo con la misma fecha.
 */
public class CargarSeccionesPorFechaAction extends OnChangePropertyBaseAction {

    @Override
    public void execute() throws Exception {
        for (String seccion : SeccionesPorFecha.cargar(getView(), (LocalDate) getNewValue())) {
            addWarning("varios_registros_misma_fecha", seccion);
        }
    }
}
