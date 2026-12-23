package org.dutrilla.controltraining.cuerpo.modelo;

import java.util.List;

import org.openxava.annotations.Chart;
import org.openxava.annotations.ChartType;
import org.openxava.annotations.View;
import org.openxava.jpa.XPersistence;

/**
 * Tablero de mando: evolución del {@link EstadoFisico} en el tiempo.
 *
 * <p>Clase transitoria (sin tabla), solo para ver. Tres gráficos de líneas con las fechas
 * en el eje horizontal; las propiedades se agrupan por escala para que las pequeñas no queden
 * aplastadas por las grandes. Muestra todos los registros, de la fecha más antigua a la más reciente.
 */
@View(members = "pesoCorporal; pesosEjercicios; cardioYAbdominales")
public class TableroMando {

    @Chart(type = ChartType.LINE, labelProperties = "dia", dataProperties = "peso")
    public List<EvolucionEstadoFisico> getPesoCorporal() {
        return evolucion();
    }

    @Chart(type = ChartType.LINE, labelProperties = "dia",
            dataProperties = "pesoBiceps, pesoPecho, pesoHombro, pesoBicepsFemoral, pesoCuadriceps")
    public List<EvolucionEstadoFisico> getPesosEjercicios() {
        return evolucion();
    }

    @Chart(type = ChartType.LINE, labelProperties = "dia", dataProperties = "minutosCardio, abdominales")
    public List<EvolucionEstadoFisico> getCardioYAbdominales() {
        return evolucion();
    }

    private List<EvolucionEstadoFisico> evolucion() {
        return XPersistence.getManager()
                .createQuery("select e from EstadoFisico e order by e.fecha", EstadoFisico.class)
                .getResultStream()
                .map(EvolucionEstadoFisico::de)
                .toList();
    }
}
