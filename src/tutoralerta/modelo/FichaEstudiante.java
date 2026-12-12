package tutoralerta.modelo;

import java.math.BigDecimal;
import java.util.List;

/**
 * Datos que muestra la ficha de un estudiante: sus notas y las fechas
 * en que faltó (de la más reciente a la más antigua).
 */
public class FichaEstudiante {

    private final List<BigDecimal> notas;
    private final List<String> fechasFaltas;

    public FichaEstudiante(List<BigDecimal> notas, List<String> fechasFaltas) {
        this.notas = notas;
        this.fechasFaltas = fechasFaltas;
    }

    public List<BigDecimal> getNotas() {
        return notas;
    }

    public List<String> getFechasFaltas() {
        return fechasFaltas;
    }
}
