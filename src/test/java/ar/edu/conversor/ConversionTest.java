package ar.edu.conversor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ConversionTest {

    private final Cotizacion cotizacion = Cotizacion.getInstancia();

    @Test
    void convierteAPesosADolares() {
        // 1617.13 * 2 pesos = 2 dólares
        assertEquals(2.0, new ConversionDolar(cotizacion).convertir(3234.26));
    }

    @Test
    void convierteAPesosAEuros() {
        assertEquals(2.0, new ConversionEuro(cotizacion).convertir(3497.92));
    }

    @Test
    void redondeaADosDecimales() {
        // 1000 / 1617.13 = 0.6183... -> 0.62
        assertEquals(0.62, new ConversionDolar(cotizacion).convertir(1000));
    }

    @Test
    void montoCeroLanzaExcepcion() {
        Conversion c = new ConversionDolar(cotizacion);
        assertThrows(IllegalArgumentException.class, () -> c.convertir(0));
    }

    @Test
    void montoNegativoLanzaExcepcion() {
        Conversion c = new ConversionEuro(cotizacion);
        assertThrows(IllegalArgumentException.class, () -> c.convertir(-50));
    }
}