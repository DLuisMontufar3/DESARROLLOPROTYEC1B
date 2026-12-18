package tutoralerta.servicio;

import java.util.List;

import org.junit.jupiter.api.Test;

import tutoralerta.modelo.Estudiante;
import tutoralerta.modelo.EstudianteEvaluado;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas de la lista de riesgo (HU-B5).
 */
class ListaRiesgoTest {

    @Test
    void listaDeRiesgoMuestraAltoPrimeroPorApellidoYOmiteElRiesgoBajo() {
        RiesgoServicio servicio = new RiesgoServicio();

        // 5 estudiantes con apellidos desordenados
        List<EstudianteEvaluado> estudiantes = List.of(
                evaluado("1700000001", "Luis", "Zambrano", 60.0, 15.0),   // Alto (asistencia < 70)
                evaluado("1700000002", "Ana", "Andrade", 75.0, 17.0),     // Medio (asistencia < 80)
                evaluado("1700000003", "Eva", "Mora", 95.0, 18.0),        // Bajo
                evaluado("1700000004", "Rosa", "Torres", 85.0, 12.0),     // Alto (promedio < 14)
                evaluado("1700000005", "Juan", "Bravo", 78.0, 16.0));     // Medio (asistencia < 80)

        List<Estudiante> lista = servicio.generarListaRiesgo(estudiantes);

        List<String> apellidos = lista.stream().map(Estudiante::getApellidos).toList();

        // Alto primero (Torres, Zambrano), luego Medio (Andrade, Bravo); Mora no aparece
        assertEquals(List.of("Torres", "Zambrano", "Andrade", "Bravo"), apellidos);
    }

    private EstudianteEvaluado evaluado(String cedula, String nombres, String apellidos,
                                        Double asistencia, Double promedio) {
        Estudiante estudiante = new Estudiante(cedula, nombres, apellidos,
                nombres.toLowerCase() + "@correo.com");
        return new EstudianteEvaluado(estudiante, asistencia, promedio);
    }
}
