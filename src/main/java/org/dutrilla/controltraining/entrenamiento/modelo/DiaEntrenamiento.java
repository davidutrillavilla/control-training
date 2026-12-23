package org.dutrilla.controltraining.entrenamiento.modelo;

import java.time.LocalDate;

import jakarta.persistence.ManyToOne;

import org.dutrilla.controltraining.entrenamiento.acciones.CargarSeccionesPorFechaAction;
import org.openxava.annotations.OnChange;
import org.openxava.annotations.ReadOnly;
import org.openxava.annotations.ReferenceView;
import org.openxava.annotations.Required;
import org.openxava.annotations.View;

import lombok.Getter;
import lombok.Setter;

/**
 * Consulta de un día de entrenamiento: se elige una fecha y se ven el cardio, el tren superior
 * y el tren inferior de ese día.
 *
 * <p>Es una clase transitoria (sin {@code @Entity}): no tiene tabla ni se graba. Los datos se
 * graban en {@link Cardio}, {@link Superior} e {@link Inferior}, que tienen como mucho un
 * registro por fecha. Al abrir el módulo se pone la fecha de hoy
 * ({@code IniciarConsultaDiaAction}) y al cambiarla se cargan las secciones de esa fecha
 * ({@link CargarSeccionesPorFechaAction}).
 */
// Vista: la fecha sola en la primera fila y debajo una sección por bloque, una bajo otra.
// Las secciones son de solo lectura.
@View(members = "fecha; cardio; superior; inferior")
@Getter
@Setter
public class DiaEntrenamiento {

    @Required
    @OnChange(CargarSeccionesPorFechaAction.class)
    private LocalDate fecha;

    @ManyToOne // en una clase transitoria OpenXava solo ve la referencia con esta anotación
    @ReferenceView("EnDia")
    @ReadOnly
    private Cardio cardio;

    @ManyToOne // en una clase transitoria OpenXava solo ve la referencia con esta anotación
    @ReferenceView("EnDia")
    @ReadOnly
    private Superior superior;

    @ManyToOne // en una clase transitoria OpenXava solo ve la referencia con esta anotación
    @ReferenceView("EnDia")
    @ReadOnly
    private Inferior inferior;
}
