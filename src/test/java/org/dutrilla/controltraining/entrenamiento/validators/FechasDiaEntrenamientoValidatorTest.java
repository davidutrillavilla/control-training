package org.dutrilla.controltraining.entrenamiento.validators;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;

import org.dutrilla.controltraining.entrenamiento.model.Cardio;
import org.dutrilla.controltraining.entrenamiento.model.Inferior;
import org.dutrilla.controltraining.entrenamiento.model.Superior;
import org.junit.Before;
import org.junit.Test;
import org.openxava.util.Messages;

/** Pruebas de {@link FechasDiaEntrenamientoValidator}. */
public class FechasDiaEntrenamientoValidatorTest {

    private static final LocalDate HOY = LocalDate.of(2026, 12, 22);
    private static final LocalDate AYER = HOY.minusDays(1);
    private static final String MENSAJE = "fecha_distinta_dia_entrenamiento";

    private FechasDiaEntrenamientoValidator validator;
    private Messages errors;

    @Before
    public void setUp() {
        validator = new FechasDiaEntrenamientoValidator();
        validator.setFecha(HOY);
        errors = new Messages();
    }

    @Test
    public void sinReferenciasNoHayErrores() {
        validator.validate(errors);
        assertTrue(errors.isEmpty());
    }

    @Test
    public void todasLasFechasIgualesNoHayErrores() {
        validator.setCardio(cardio(HOY));
        validator.setSuperior(superior(HOY));
        validator.setInferior(inferior(HOY));
        validator.validate(errors);
        assertTrue(errors.isEmpty());
    }

    @Test
    public void cardioDeOtroDiaDaError() {
        validator.setCardio(cardio(AYER));
        validator.validate(errors);
        assertTrue(errors.contains(MENSAJE));
    }

    @Test
    public void superiorDeOtroDiaDaError() {
        validator.setSuperior(superior(AYER));
        validator.validate(errors);
        assertTrue(errors.contains(MENSAJE));
    }

    @Test
    public void inferiorDeOtroDiaDaError() {
        validator.setInferior(inferior(AYER));
        validator.validate(errors);
        assertTrue(errors.contains(MENSAJE));
    }

    @Test
    public void unErrorPorCadaReferenciaDistinta() {
        validator.setCardio(cardio(AYER));
        validator.setSuperior(superior(HOY));
        validator.setInferior(inferior(AYER));
        validator.validate(errors);
        assertEquals(2, errors.getIds().size());
    }

    @Test
    public void sinFechaDelDiaNoSeComprueba() {
        validator.setFecha(null);
        validator.setCardio(cardio(AYER));
        validator.validate(errors);
        assertTrue(errors.isEmpty());
    }

    private static Cardio cardio(LocalDate fecha) {
        Cardio cardio = new Cardio();
        cardio.setFecha(fecha);
        return cardio;
    }

    private static Superior superior(LocalDate fecha) {
        Superior superior = new Superior();
        superior.setFecha(fecha);
        return superior;
    }

    private static Inferior inferior(LocalDate fecha) {
        Inferior inferior = new Inferior();
        inferior.setFecha(fecha);
        return inferior;
    }
}
