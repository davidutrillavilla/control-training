package org.dutrilla.controltraining.entrenamiento.model;

import java.time.LocalDate;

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
 * Series de tren inferior hechas en un día, por grupo muscular.
 *
 * <p>Los campos de series son {@link Integer} para que puedan quedar vacíos.
 * El identificador (UUID oculto) lo pone {@link Identifiable}.
 */
@Entity
@Table(name = "inferior")
@Getter
@Setter
public class Inferior extends Identifiable {

    /** Día del entrenamiento. Al crear un registro se propone el día de hoy. */
    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "series_gemelos")
    private Integer seriesGemelos;

    @Column(name = "series_biceps")
    private Integer seriesBiceps;

    @Column(name = "series_triceps")
    private Integer seriesTriceps;

    @Column(name = "series_sentadillas")
    private Integer seriesSentadillas;

    @Column(name = "series_abductores")
    private Integer seriesAbductores;

    @Column(name = "series_aductores")
    private Integer seriesAductores;
}
