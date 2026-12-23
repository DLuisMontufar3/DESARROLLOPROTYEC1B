package tutoralerta.servicio;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import tutoralerta.modelo.Estudiante;
import tutoralerta.modelo.EstudianteEvaluado;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;

/**
 * Clasificación de riesgo académico (HU-B5).
 * Un valor null (asistencia o promedio) significa "sin dato" y no cuenta para el nivel.
 */
public class RiesgoServicio {

    private static final String ALTO = "Alto";
    private static final String MEDIO = "Medio";
    private static final String BAJO = "Bajo";

    private static final double ASISTENCIA_RIESGO_ALTO = 70.0;
    private static final double ASISTENCIA_RIESGO_MEDIO = 80.0;
    private static final double PROMEDIO_RIESGO_ALTO = 14.0;
    private static final double PROMEDIO_RIESGO_MEDIO = 16.0;

    /**
     * Los niveles se revisan en orden: primero Alto (asistencia menor a 70 o promedio menor a 14),
     * después Medio (asistencia menor a 80 o promedio menor a 16) y, si no, Bajo.
     */
    public String clasificarRiesgo(Double porcentajeAsistencia,
                                  Double promedio) {

        if (estaPorDebajoDelLimite(porcentajeAsistencia, ASISTENCIA_RIESGO_ALTO)
                || estaPorDebajoDelLimite(promedio, PROMEDIO_RIESGO_ALTO)) {
            return ALTO;
        }

        if (estaPorDebajoDelLimite(porcentajeAsistencia, ASISTENCIA_RIESGO_MEDIO)
                || estaPorDebajoDelLimite(promedio, PROMEDIO_RIESGO_MEDIO)) {
            return MEDIO;
        }

        return BAJO;
    }

    private boolean estaPorDebajoDelLimite(Double valor, double limite) {
        return valor != null && valor < limite;
    }

    public List<Estudiante> generarListaRiesgo(List<EstudianteEvaluado> estudiantes) {
        List<EstudianteEvaluado> enRiesgo = filtrarEstudiantesEnRiesgo(estudiantes);
        ordenarPorRiesgoYApellido(enRiesgo);
        return extraerEstudiantes(enRiesgo);
    }

    private List<EstudianteEvaluado> filtrarEstudiantesEnRiesgo(
            List<EstudianteEvaluado> estudiantes) {
        List<EstudianteEvaluado> enRiesgo = new ArrayList<>();

        for (EstudianteEvaluado evaluado : estudiantes) {
            if (!BAJO.equals(nivelDe(evaluado))) {
                enRiesgo.add(evaluado);
            }
        }

        return enRiesgo;
    }

    private void ordenarPorRiesgoYApellido(List<EstudianteEvaluado> enRiesgo) {
        Collator collator = Collator.getInstance(Locale.forLanguageTag("es-EC"));
        collator.setStrength(Collator.PRIMARY);

        enRiesgo.sort(Comparator
                .comparingInt((EstudianteEvaluado e) -> ALTO.equals(nivelDe(e)) ? 0 : 1)
                .thenComparing((EstudianteEvaluado e) -> e.getEstudiante().getApellidos(), collator));
    }

    private List<Estudiante> extraerEstudiantes(List<EstudianteEvaluado> enRiesgo) {
        List<Estudiante> lista = new ArrayList<>();

        for (EstudianteEvaluado evaluado : enRiesgo) {
            lista.add(evaluado.getEstudiante());
        }

        return lista;
    }

    private String nivelDe(EstudianteEvaluado evaluado) {
        return clasificarRiesgo(evaluado.getPorcentajeAsistencia(), evaluado.getPromedio());
    }

    /**
     * Arma la evaluación de un estudiante a partir de sus registros.
     * Si no tiene sesiones o no tiene notas, ese valor queda en null (sin dato).
     */
    public EstudianteEvaluado evaluar(Estudiante estudiante,
                                      List<RegistroAsistencia> asistencias,
                                      List<Nota> notas) {
        return new EstudianteEvaluado(
                estudiante,
                calcularPorcentajeAsistencia(asistencias),
                calcularPromedio(notas));
    }

    private Double calcularPorcentajeAsistencia(List<RegistroAsistencia> asistencias) {
        if (asistencias.isEmpty()) {
            return null;
        }

        int presentes = 0;
        for (RegistroAsistencia registro : asistencias) {
            if (registro.isPresente()) {
                presentes++;
            }
        }

        return presentes * 100.0 / asistencias.size();
    }

    private Double calcularPromedio(List<Nota> notas) {
        if (notas.isEmpty()) {
            return null;
        }

        double suma = 0.0;
        for (Nota nota : notas) {
            suma += nota.getValor().doubleValue();
        }

        return suma / notas.size();
    }
}
