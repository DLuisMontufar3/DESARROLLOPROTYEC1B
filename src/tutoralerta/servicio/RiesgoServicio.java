package tutoralerta.servicio;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import tutoralerta.modelo.Estudiante;
import tutoralerta.modelo.EstudianteEvaluado;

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
        List<EstudianteEvaluado> enRiesgo = new ArrayList<>();
        for (EstudianteEvaluado evaluado : estudiantes) {
            if (!"Bajo".equals(nivelDe(evaluado))) {
                enRiesgo.add(evaluado);
            }
        }

        Collator collator = Collator.getInstance(Locale.forLanguageTag("es-EC"));
        collator.setStrength(Collator.PRIMARY); // ignora tildes y mayusculas, como la lista de estudiantes

        enRiesgo.sort(Comparator
                .comparingInt((EstudianteEvaluado e) -> "Alto".equals(nivelDe(e)) ? 0 : 1)
                .thenComparing((EstudianteEvaluado e) -> e.getEstudiante().getApellidos(), collator));

        List<Estudiante> lista = new ArrayList<>();
        for (EstudianteEvaluado evaluado : enRiesgo) {
            lista.add(evaluado.getEstudiante());
        }
        return lista;
    }

    private String nivelDe(EstudianteEvaluado evaluado) {
        return clasificarRiesgo(evaluado.getPorcentajeAsistencia(), evaluado.getPromedio());
    }

}
