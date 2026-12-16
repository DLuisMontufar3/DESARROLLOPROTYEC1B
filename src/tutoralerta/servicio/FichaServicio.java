package tutoralerta.servicio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import tutoralerta.modelo.FichaEstudiante;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;

public class FichaServicio {

    public String calcularPorcentajeAsistencia(int presentes, int registradas) {
        if (registradas == 0) {
            return "Sin datos";
        }
        double porcentaje = ((double) presentes / registradas) * 100.0;
        return String.format(Locale.forLanguageTag("es-EC"), "%.1f %%", porcentaje);
    }

    public String calcularPromedio(List<Double> notas) {
        double suma = 0.0;
        if (notas.isEmpty()) {
            return "Sin notas";
        }

        for (double nota : notas) {
            suma += nota;
        }

        double promedio = suma / notas.size();

        return String.format(Locale.forLanguageTag("es-EC"), "%.2f", promedio);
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
