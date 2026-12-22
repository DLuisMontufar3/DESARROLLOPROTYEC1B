/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package tutoralerta.servicio;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NotaServicioValidacionTest {

    @Test
    void rechazaNotaVacia() {
        assertThrows(IllegalArgumentException.class,
                () -> NotaServicio.validarNota(""));
    }

    @Test
    void rechazaValorNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> NotaServicio.validarNota(null));
    }

    @Test
    void rechazaLetras() {
        assertThrows(IllegalArgumentException.class,
                () -> NotaServicio.validarNota("abc"));
    }

    @Test
    void rechazaNumeroNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> NotaServicio.validarNota("-5"));
    }

    @Test
    void rechazaNotaMayorAlMaximo() {
        assertThrows(IllegalArgumentException.class,
                () -> NotaServicio.validarNota("25"));
    }

    @Test
    void rechazaMasDeDosDecimales() {
        assertThrows(IllegalArgumentException.class,
                () -> NotaServicio.validarNota("15.555"));
    }

    @Test
    void aceptaNotaValida() {
        assertEquals(new BigDecimal("18.00"),
                NotaServicio.validarNota("18"));
    }

    @Test
    void aceptaDecimalConComa() {
        assertEquals(new BigDecimal("15.50"),
                NotaServicio.validarNota("15,5"));
    }
}
