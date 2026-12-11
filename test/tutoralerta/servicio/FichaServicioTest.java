package tutoralerta.servicio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas de la ficha del estudiante (HU-B4).
 */
class FichaServicioTest {

    @Test
    void porcentajeAsistenciaCon7De8Sesiones() {
        FichaServicio ficha = new FichaServicio();

        // presentes: 7, sesiones registradas: 8
        assertEquals("87,5 %", ficha.calcularPorcentajeAsistencia(7, 8));
    }
}
