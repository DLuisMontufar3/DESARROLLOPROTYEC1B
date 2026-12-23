
package tutoralerta.servicio;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import tutoralerta.modelo.FichaEstudiante;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;

/**
 * Gestiona la información académica que se muestra
 * en la ficha de cada estudiante.
 */
public class FichaServicio {

    /**
     * Calcula el porcentaje de asistencia.
     */
    public String calcularPorcentajeAsistencia(
            int presentes, int registradas) {

        if (registradas == 0) {
            return "Sin datos";
        }

        double porcentaje =
                ((double) presentes / registradas) * 100.0;

        return String.format(
                Locale.forLanguageTag("es-EC"),
                "%.1f %%", porcentaje);
    }

    /**
     * Calcula el promedio de las notas.
     */
    public String calcularPromedio(List<Double> notas) {

        if (notas == null || notas.isEmpty()) {
            return "Sin notas";
        }

        double suma = 0.0;

        for (double nota : notas) {
            suma += nota;
        }

        double promedio = suma / notas.size();

        return String.format(
                Locale.forLanguageTag("es-EC"),
                "%.2f", promedio);
    }

    /**
     * Construye la ficha con las notas y las fechas
     * en que el estudiante faltó.
     */
    public FichaEstudiante construirFicha(
            List<Nota> notas,
            List<RegistroAsistencia> asistencias) {

        List<BigDecimal> valores = new ArrayList<>();

        if (notas != null) {
            for (Nota nota : notas) {
                if (nota.getValor() != null) {
                    valores.add(nota.getValor());
                }
            }
        }

        List<String> fechasFaltas = new ArrayList<>();

        if (asistencias != null) {
            for (RegistroAsistencia registro : asistencias) {
                if (!registro.isPresente()) {
                    fechasFaltas.add(registro.getFecha());
                }
            }
        }

        fechasFaltas.sort(Comparator.reverseOrder());

        return new FichaEstudiante(valores, fechasFaltas);
    }

    /**
     * Recupera los registros guardados de un estudiante
     * y construye su ficha académica.
     */
    public FichaEstudiante obtenerFicha(String cedula)
            throws IOException {

        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un estudiante.");
        }

        NotaServicio notaServicio = new NotaServicio();
        AsistenciaServicio asistenciaServicio =
                new AsistenciaServicio();

        List<Nota> notas =
                notaServicio.obtenerNotasEstudiante(cedula);

        List<RegistroAsistencia> asistencias =
                asistenciaServicio.obtenerRegistrosEstudiante(cedula);

        return construirFicha(notas, asistencias);
    }
}
