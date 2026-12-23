package org.dutrilla.controltraining.entrenamiento.modelo;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import org.dutrilla.controltraining.entrenamiento.validadores.FechaUnicaValidator;
import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.EntityValidator;
import org.openxava.annotations.PropertyValue;
import org.openxava.annotations.Required;
import org.openxava.annotations.View;
import org.openxava.annotations.Views;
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
// Sin dos registros con la misma fecha (cada día carga uno de cada tipo)
@EntityValidator(value = FechaUnicaValidator.class, properties = {
        @PropertyValue(name = "tipo", value = "Inferior"),
        @PropertyValue(name = "id"),
        @PropertyValue(name = "fecha")
})
/*
 * Vistas. Por defecto: la fecha sola en la primera fila y los campos en fila debajo.
 * "EnDia": para mostrarlo dentro de {@link DiaEntrenamiento}, sin la fecha (vale la del día).
 */
@Views({
        @View(members = "fecha; seriesGemelos, seriesBiceps, seriesTriceps, seriesSentadillas, seriesAbductores, seriesAductores"),
        @View(name = "EnDia", members = "seriesGemelos, seriesBiceps, seriesTriceps, seriesSentadillas, seriesAbductores, seriesAductores")
})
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
