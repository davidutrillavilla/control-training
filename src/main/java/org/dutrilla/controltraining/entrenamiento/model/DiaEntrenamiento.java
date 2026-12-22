package org.dutrilla.controltraining.entrenamiento.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

import org.dutrilla.controltraining.entrenamiento.validators.FechasDiaEntrenamientoValidator;
import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.EntityValidator;
import org.openxava.annotations.PropertyValue;
import org.openxava.annotations.Required;
import org.openxava.calculators.CurrentLocalDateCalculator;
import org.openxava.model.Identifiable;

import lombok.Getter;
import lombok.Setter;

/**
 * Un día de entrenamiento: junta el cardio, el tren superior y el tren inferior de ese día.
 *
 * <p>Cada referencia es uno a uno: un día tiene como mucho un registro de cada tipo.
 * Al guardar se comprueba que sus fechas coinciden con la del día
 * ({@link FechasDiaEntrenamientoValidator}).
 * El identificador (UUID oculto) lo pone {@link Identifiable}.
 */
@Entity
@Table(name = "dia_entrenamiento")
@EntityValidator(value = FechasDiaEntrenamientoValidator.class, properties = {
        @PropertyValue(name = "fecha"),
        @PropertyValue(name = "cardio"),
        @PropertyValue(name = "superior"),
        @PropertyValue(name = "inferior")
})
@Getter
@Setter
public class DiaEntrenamiento extends Identifiable {

    /** Día del entrenamiento. Al crear un registro se propone el día de hoy. */
    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    @Column(name = "fecha")
    private LocalDate fecha;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cardio_id")
    private Cardio cardio;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "superior_id")
    private Superior superior;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inferior_id")
    private Inferior inferior;
}
