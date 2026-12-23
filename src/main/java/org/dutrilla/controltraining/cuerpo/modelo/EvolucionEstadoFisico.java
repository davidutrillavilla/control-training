package org.dutrilla.controltraining.cuerpo.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import lombok.Getter;
import lombok.Setter;

/**
 * Un punto de los gráficos de {@link TableroMando}: los valores de un {@link EstadoFisico}
 * en su fecha, ya en números que se pueden dibujar.
 *
 * <p>Clase transitoria (sin tabla). El tiempo de cardio se guarda en horas con decimales y aquí
 * se pasa a minutos ({@code minutosCardio}), para que quede en escala parecida a las abdominales.
 */
@Getter
@Setter
public class EvolucionEstadoFisico {

    private static final DateTimeFormatter DIA_MES = DateTimeFormatter.ofPattern("dd/MM");

    private LocalDate fecha;
    /** Fecha como día/mes (13/12): es la etiqueta del eje horizontal de los gráficos. */
    private String dia;
    private BigDecimal peso;
    private Integer minutosCardio;
    private Integer abdominales;
    private Integer pesoBiceps;
    private Integer pesoPecho;
    private Integer pesoHombro;
    private Integer pesoBicepsFemoral;
    private Integer pesoCuadriceps;

    static EvolucionEstadoFisico de(EstadoFisico estado) {
        EvolucionEstadoFisico punto = new EvolucionEstadoFisico();
        punto.fecha = estado.getFecha();
        punto.dia = estado.getFecha().format(DIA_MES);
        punto.peso = estado.getPeso();
        punto.minutosCardio = enMinutos(estado.getTiempoCardio());
        punto.abdominales = estado.getAbdominales();
        punto.pesoBiceps = estado.getPesoBiceps();
        punto.pesoPecho = estado.getPesoPecho();
        punto.pesoHombro = estado.getPesoHombro();
        punto.pesoBicepsFemoral = estado.getPesoBicepsFemoral();
        punto.pesoCuadriceps = estado.getPesoCuadriceps();
        return punto;
    }

    /** Horas con decimales a minutos enteros: 0,50 h son 30 min. */
    static Integer enMinutos(BigDecimal horas) {
        return horas == null ? null : horas.multiply(BigDecimal.valueOf(60)).setScale(0, RoundingMode.HALF_UP).intValue();
    }
}
