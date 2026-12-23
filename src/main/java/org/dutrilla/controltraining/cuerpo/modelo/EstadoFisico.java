package org.dutrilla.controltraining.cuerpo.modelo;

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
import org.openxava.calculators.CurrentLocalDateCalculator;
import org.openxava.model.Identifiable;

import lombok.Getter;
import lombok.Setter;

/**
 * Estado físico del cuerpo en una fecha: peso corporal, tiempo de cardio que se aguanta
 * y peso que se mueve en cada ejercicio de referencia.
 *
 * <p>El peso corporal lleva un decimal (78,5 kg); los pesos de los ejercicios y las abdominales
 * son enteros. El tiempo de cardio va en horas con dos decimales (0,50 es media hora).
 * El identificador (UUID oculto) lo pone {@link Identifiable}.
 */
@Entity
@Table(name = "estado_fisico")
// Sin dos registros con la misma fecha
@EntityValidator(value = FechaUnicaValidator.class, properties = {
        @PropertyValue(name = "tipo", value = "EstadoFisico"),
        @PropertyValue(name = "id"),
        @PropertyValue(name = "fecha")
})
// Fecha y peso solos en su fila; luego tiempo de cardio y abdominales; al final los pesos de ejercicios
@View(members = "fecha; peso; tiempoCardio, abdominales; pesoBiceps, pesoPecho, pesoHombro, pesoBicepsFemoral, pesoCuadriceps")
@Getter
@Setter
public class EstadoFisico extends Identifiable {

    /** Día de la medida. Al crear un registro se propone el día de hoy. */
    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    @Column(name = "fecha")
    private LocalDate fecha;

    /** Peso corporal en kg, con un decimal. */
    @Column(name = "peso", precision = 5, scale = 1)
    private BigDecimal peso;

    /** Tiempo de cardio en horas con dos decimales: media hora es 0,50. */
    @Column(name = "tiempo_cardio", precision = 4, scale = 2)
    private BigDecimal tiempoCardio;

    @Column(name = "peso_biceps")
    private Integer pesoBiceps;

    @Column(name = "peso_pecho")
    private Integer pesoPecho;

    @Column(name = "peso_hombro")
    private Integer pesoHombro;

    @Column(name = "peso_biceps_femoral")
    private Integer pesoBicepsFemoral;

    @Column(name = "peso_cuadriceps")
    private Integer pesoCuadriceps;

    @Column(name = "abdominales")
    private Integer abdominales;
}
