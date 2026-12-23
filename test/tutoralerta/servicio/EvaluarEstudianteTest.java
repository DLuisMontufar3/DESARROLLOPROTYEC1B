package tutoralerta.servicio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import tutoralerta.modelo.Estudiante;
import tutoralerta.modelo.EstudianteEvaluado;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Pruebas de la evaluación de un estudiante a partir de sus registros (HU-B5).
 */
class EvaluarEstudianteTest {

    private static final String CEDULA = "1700000012";

    @Test
    void evaluaAsistenciaYPromedioConSieteDeOchoSesionesYNotas14_16_15() {
        RiesgoServicio servicio = new RiesgoServicio();
        Estudiante estudiante = new Estudiante(CEDULA, "Ana", "Paredes", "ana@correo.com");

        // 8 sesiones registradas, 7 presentes
        List<RegistroAsistencia> asistencias = new ArrayList<>();
        for (int dia = 1; dia <= 8; dia++) {
            boolean presente = dia != 8;
            asistencias.add(new RegistroAsistencia(CEDULA, "2026-12-0" + dia, presente));
        }

        List<Nota> notas = List.of(
                new Nota(1, CEDULA, new BigDecimal("14")),
                new Nota(2, CEDULA, new BigDecimal("16")),
                new Nota(3, CEDULA, new BigDecimal("15")));

        EstudianteEvaluado evaluado = servicio.evaluar(estudiante, asistencias, notas);

        assertSame(estudiante, evaluado.getEstudiante());
        assertEquals(87.5, evaluado.getPorcentajeAsistencia(), 0.001);
        assertEquals(15.0, evaluado.getPromedio(), 0.001);
    }

    @Test
    void estudianteSinSesionesNiNotasQuedaConAsistenciaYPromedioNulos() {
        RiesgoServicio servicio = new RiesgoServicio();
        Estudiante estudiante = new Estudiante(CEDULA, "Ana", "Paredes", "ana@correo.com");

        EstudianteEvaluado evaluado = servicio.evaluar(estudiante, List.of(), List.of());

        assertNull(evaluado.getPorcentajeAsistencia());
        assertNull(evaluado.getPromedio());
    }
}
