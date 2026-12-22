package org.dutrilla.controltraining.entrenamiento.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.Required;
import org.openxava.calculators.CurrentLocalDateCalculator;
import org.openxava.model.Identifiable;

import lombok.Getter;
import lombok.Setter;

/**
 * Tiempo dedicado a cada tipo de cardio en un día.
 *
 * <p>Cada campo de cardio es una duración en horas y minutos. Se guarda como {@link LocalTime}
 * porque OpenXava trae un editor de horas y minutos para ese tipo; el máximo es 23:59.
 * El identificador (UUID oculto) lo pone {@link Identifiable}.
 */
@Entity
@Table(name = "cardio")
@Getter
@Setter
public class Cardio extends Identifiable {

    /** Día del cardio. Al crear un registro se propone el día de hoy. */
    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "marcha")
    private LocalTime marcha;

    @Column(name = "correr")
    private LocalTime correr;

    @Column(name = "bici")
    private LocalTime bici;

    @Column(name = "eliptica")
    private LocalTime eliptica;
}
