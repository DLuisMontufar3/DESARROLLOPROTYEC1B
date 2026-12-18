package tutoralerta.servicio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas de la clasificación de riesgo (HU-B5).
 */
class RiesgoServicioTest {

    @Test
    void clasificaNivelSegunAsistenciaYPromedio() {
        RiesgoServicio riesgo = new RiesgoServicio();

        // 85 % de asistencia y promedio 13: Alto, por el promedio
        assertEquals("Alto", riesgo.clasificarRiesgo(85.0, 13.0));

        // 75 % de asistencia y promedio 18: Medio, por la asistencia
        assertEquals("Medio", riesgo.clasificarRiesgo(75.0, 18.0));
    }
}
