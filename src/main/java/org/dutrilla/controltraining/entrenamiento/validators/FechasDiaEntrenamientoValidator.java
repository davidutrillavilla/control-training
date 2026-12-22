package org.dutrilla.controltraining.entrenamiento.validators;

import java.time.LocalDate;

import org.dutrilla.controltraining.entrenamiento.model.Cardio;
import org.dutrilla.controltraining.entrenamiento.model.Inferior;
import org.dutrilla.controltraining.entrenamiento.model.Superior;
import org.openxava.util.Messages;
import org.openxava.validators.IValidator;

import lombok.Getter;
import lombok.Setter;

/**
 * Comprueba que el cardio, el superior y el inferior de un día de entrenamiento
 * tienen la misma fecha que el día.
 *
 * <p>OpenXava rellena los campos con los valores del día antes de llamar a {@link #validate}.
 * Las referencias vacías no se comprueban.
 */
@Getter
@Setter
public class FechasDiaEntrenamientoValidator implements IValidator {

    private LocalDate fecha;
    private Cardio cardio;
    private Superior superior;
    private Inferior inferior;

    @Override
    public void validate(Messages errors) {
        if (fecha == null) {
            return; // @Required ya avisa de que falta la fecha
        }
        if (cardio != null) {
            comprobar(errors, "cardio", cardio.getFecha());
        }
        if (superior != null) {
            comprobar(errors, "superior", superior.getFecha());
        }
        if (inferior != null) {
            comprobar(errors, "inferior", inferior.getFecha());
        }
    }

    private void comprobar(Messages errors, String referencia, LocalDate fechaReferencia) {
        if (!fecha.equals(fechaReferencia)) {
            errors.add("fecha_distinta_dia_entrenamiento", referencia);
        }
    }
}
