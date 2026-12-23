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

    @Test
    void clasificaRiesgoEnValoresLimite() {
        RiesgoServicio riesgo = new RiesgoServicio();

        assertEquals("Medio", riesgo.clasificarRiesgo(70.0, 17.0));
        assertEquals("Bajo", riesgo.clasificarRiesgo(90.0, 16.0));
    }

    @Test
    void clasificaRiesgoCuandoEstudianteNoTieneNotas() {
        RiesgoServicio riesgo = new RiesgoServicio();

        assertEquals("Medio", riesgo.clasificarRiesgo(75.0, null));
    }

    @Test
    void priorizaRiesgoAltoSobreRiesgoMedio() {
        RiesgoServicio riesgo = new RiesgoServicio();

        assertEquals("Alto",
                riesgo.clasificarRiesgo(65.0, 15.0));
    }

    @Test
    void clasificaRiesgoCuandoEstudianteNoTieneSesiones() {
        RiesgoServicio riesgo = new RiesgoServicio();

        assertEquals("Medio",
                riesgo.clasificarRiesgo(null, 15.0));

        assertEquals("Alto",
                riesgo.clasificarRiesgo(null, 13.0));
    }
}
