package org.dutrilla.controltraining.entrenamiento.validadores;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openxava.jpa.XPersistence;
import org.openxava.util.Messages;
import org.openxava.validators.IValidator;

import lombok.Getter;
import lombok.Setter;

/**
 * Impide grabar dos registros del mismo tipo (Cardio, Superior, Inferior o EstadoFisico) con la misma fecha:
 * así cada día de entrenamiento carga, como mucho, un registro de cada tipo.
 *
 * <p>{@code tipo} es el nombre de la entidad (valor fijo en {@code @EntityValidator}).
 * {@code id} es el del registro que se graba: vacío si es nuevo, y si se modifica se excluye
 * a sí mismo de la búsqueda. La base de datos lo garantiza además con una restricción única
 * (Liquibase, cambios 002 y 004).
 */
@Getter
@Setter
public class FechaUnicaValidator implements IValidator {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String tipo;
    private String id;
    private LocalDate fecha;

    @Override
    public void validate(Messages errors) {
        if (fecha == null) {
            return; // de la fecha vacía ya avisa @Required
        }
        if (cuantosConLaMismaFecha() > 0) {
            errors.add("fecha_repetida", tipo, fecha.format(FORMATO));
        }
    }

    private long cuantosConLaMismaFecha() {
        boolean nuevo = id == null || id.isBlank();
        String jpql = "select count(e) from " + tipo + " e where e.fecha = :fecha"
                + (nuevo ? "" : " and e.id <> :id");
        var consulta = XPersistence.getManager().createQuery(jpql, Long.class)
                .setParameter("fecha", fecha);
        if (!nuevo) {
            consulta.setParameter("id", id);
        }
        return consulta.getSingleResult();
    }
}
