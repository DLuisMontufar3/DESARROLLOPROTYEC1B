package tutoralerta.servicio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import tutoralerta.modelo.FichaEstudiante;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;

/**
 * Datos calculados para la ficha del estudiante (HU-B4).
 */
public class FichaServicio {

    /**
     * Porcentaje de asistencia con un decimal:
     * presentes / sesiones registradas * 100 (ejemplo: 7 de 8 -> "87,5 %").
     * Si no hay sesiones registradas devuelve "Sin datos".
     */
    public String calcularPorcentajeAsistencia(int presentes, int sesionesRegistradas) {
        if (sesionesRegistradas == 0) {
            return "Sin datos";
        }

        BigDecimal porcentaje = BigDecimal.valueOf(presentes)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(sesionesRegistradas), 1, RoundingMode.HALF_UP);

        return porcentaje.toPlainString().replace('.', ',') + " %";
    }

    /**
     * Promedio de las notas con dos decimales (ejemplo: 14, 16 y 15 -> "15,00").
     */
    public String calcularPromedio(List<BigDecimal> notas) {
        BigDecimal suma = BigDecimal.ZERO;
        for (BigDecimal nota : notas) {
            suma = suma.add(nota);
        }
        BigDecimal promedio = suma.divide(
                BigDecimal.valueOf(notas.size()), 2, RoundingMode.HALF_UP);

        return promedio.toPlainString().replace('.', ',');
    }

    /**
     * Arma la ficha: todas las notas y las fechas en que faltó
     * (de la más reciente a la más antigua).
     */
    public FichaEstudiante construirFicha(List<Nota> notas, List<RegistroAsistencia> asistencias) {
        List<BigDecimal> valores = new ArrayList<>();
        for (Nota nota : notas) {
            valores.add(nota.getValor());
        }

        List<String> fechasFaltas = new ArrayList<>();
        for (RegistroAsistencia registro : asistencias) {
            if (!registro.isPresente()) {
                fechasFaltas.add(registro.getFecha());
            }
        }
        fechasFaltas.sort(Comparator.reverseOrder());

        return new FichaEstudiante(valores, fechasFaltas);
    }
}
