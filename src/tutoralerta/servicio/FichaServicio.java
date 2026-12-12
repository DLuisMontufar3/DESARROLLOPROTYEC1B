package tutoralerta.servicio;

import java.util.Locale;
import java.util.List;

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

        for (double nota : notas) {
            suma += nota;
        }

        double promedio = suma / notas.size();

        return String.format(Locale.forLanguageTag("es-EC"), "%.2f", promedio);
    }
}
