package tutoralerta.servicio;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

import tutoralerta.modelo.FichaEstudiante;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas de la ficha con notas y fechas de faltas (HU-B4).
 */
class FichaCompletaTest {

    @Test
    void fichaMuestraTodasLasNotasYLasFaltasDeLaMasRecienteALaMasAntigua() {
        FichaServicio servicio = new FichaServicio();
        List<Nota> notas = List.of(
                new Nota(1, "1700000011", new BigDecimal("14")),
                new Nota(2, "1700000011", new BigDecimal("16")),
                new Nota(3, "1700000011", new BigDecimal("15")));
        List<RegistroAsistencia> asistencias = List.of(
                new RegistroAsistencia("1700000011", "2026-12-03", false),
                new RegistroAsistencia("1700000011", "2026-12-05", true),
                new RegistroAsistencia("1700000011", "2026-12-09", false),
                new RegistroAsistencia("1700000011", "2026-12-07", false));

        FichaEstudiante ficha = servicio.construirFicha(notas, asistencias);

        assertEquals(
                List.of(new BigDecimal("14"), new BigDecimal("16"), new BigDecimal("15")),
                ficha.getNotas());
        assertEquals(
                List.of("2026-12-09", "2026-12-07", "2026-12-03"),
                ficha.getFechasFaltas());
    }
}
