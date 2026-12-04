package ar.edu.conversor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ConversorFacadeTest {

    private final ConversorFacade conversor = new ConversorFacade();

    @Test
    void convierteADolares() {
        assertEquals(2.0, conversor.convertir(3234.26, Moneda.DOLAR));
    }

    @Test
    void convierteAEuros() {
        assertEquals(2.0, conversor.convertir(3497.92, Moneda.EURO));
    }

    @Test
    void monedaNulaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> conversor.convertir(100, null));
    }

    @Test
    void montoInvalidoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> conversor.convertir(0, Moneda.DOLAR));
    }
}