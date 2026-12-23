package org.dutrilla.controltraining.entrenamiento.modelo;

import java.math.BigDecimal;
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
 * Tiempo dedicado a cada tipo de cardio en un día.
 *
 * <p>Cada campo de cardio es una duración en horas con dos decimales: media hora es 0,50.
 * El identificador (UUID oculto) lo pone {@link Identifiable}.
 */
@Entity
@Table(name = "cardio")
// Sin dos registros con la misma fecha (cada día carga uno de cada tipo)
@EntityValidator(value = FechaUnicaValidator.class, properties = {
        @PropertyValue(name = "tipo", value = "Cardio"),
        @PropertyValue(name = "id"),
        @PropertyValue(name = "fecha")
})
/*
 * Vistas. Por defecto: la fecha sola en la primera fila y los campos en fila debajo.
 * "EnDia": para mostrarlo dentro de {@link DiaEntrenamiento}, sin la fecha (vale la del día).
 */
@Views({
        @View(members = "fecha; marcha, correr, bici, eliptica"),
        @View(name = "EnDia", members = "marcha, correr, bici, eliptica")
})
@Getter
@Setter
public class Cardio extends Identifiable {

    /** Día del cardio. Al crear un registro se propone el día de hoy. */
    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "marcha", precision = 4, scale = 2)
    private BigDecimal marcha;

    @Column(name = "correr", precision = 4, scale = 2)
    private BigDecimal correr;

    @Column(name = "bici", precision = 4, scale = 2)
    private BigDecimal bici;

    @Column(name = "eliptica", precision = 4, scale = 2)
    private BigDecimal eliptica;
}
