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

public class RiesgoServicio {

    public String clasificarRiesgo(Double porcentajeAsistencia,
                                  Double promedio) {

        if (estaPorDebajoDelLimite(porcentajeAsistencia, 70.0)
                || estaPorDebajoDelLimite(promedio, 14.0)) {
            return "Alto";
        }

        if (estaPorDebajoDelLimite(porcentajeAsistencia, 80.0)
                || estaPorDebajoDelLimite(promedio, 16.0)) {
            return "Medio";
        }

        return "Bajo";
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
            if (!"Bajo".equals(nivelDe(evaluado))) {
                enRiesgo.add(evaluado);
            }
        }

        return enRiesgo;
    }

    private void ordenarPorRiesgoYApellido(List<EstudianteEvaluado> enRiesgo) {
        Collator collator = Collator.getInstance(Locale.forLanguageTag("es-EC"));
        collator.setStrength(Collator.PRIMARY);

        enRiesgo.sort(Comparator
                .comparingInt((EstudianteEvaluado e) -> "Alto".equals(nivelDe(e)) ? 0 : 1)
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
