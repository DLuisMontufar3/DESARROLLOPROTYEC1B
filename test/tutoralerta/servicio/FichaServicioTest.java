package tutoralerta.servicio;

import java.util.List;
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

    @Test
    void promedioDeNotas14_16_15Retorna15ConDosDecimales() {
        FichaServicio ficha = new FichaServicio();

        // notas: 14, 16 y 15
        assertEquals("15,00", ficha.calcularPromedio(List.of(14.0, 16.0, 15.0)));
    
    }
    
    @Test
    void sinSesionesRegistradasMuestraSinDatos() {
        FichaServicio ficha = new FichaServicio();

        // presentes: 0, sesiones registradas: 0
        assertEquals("Sin datos",
            ficha.calcularPorcentajeAsistencia(0, 0));
    }
    
        @Test
    void promedioSinNotasMuestraSinNotas() {
        FichaServicio ficha = new FichaServicio();

        // sin ninguna nota registrada
        assertEquals("Sin notas", ficha.calcularPromedio(List.of()));
    }
}
