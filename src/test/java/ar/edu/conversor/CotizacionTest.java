package ar.edu.conversor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CotizacionTest {

    @Test
    void siempreDevuelveLaMismaInstancia() {
        assertSame(Cotizacion.getInstancia(), Cotizacion.getInstancia());
    }

    @Test
    void devuelveCotizacionDelDolar() {
        assertEquals(1617.13, Cotizacion.getInstancia().obtenerCotizacion(Moneda.DOLAR));
    }

    @Test
    void devuelveCotizacionDelEuro() {
        assertEquals(1748.96, Cotizacion.getInstancia().obtenerCotizacion(Moneda.EURO));
    }

    @Test
    void monedaNulaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> Cotizacion.getInstancia().obtenerCotizacion(null));
    }
}