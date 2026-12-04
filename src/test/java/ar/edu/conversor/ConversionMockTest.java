package ar.edu.conversor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ConversionMockTest {

    // Cotizacion "falsa"
    @Mock
    Cotizacion cotizacion;

    @Test
    void convierteADolaresConCotizacionSimulada() {
        when(cotizacion.obtenerCotizacion(Moneda.DOLAR)).thenReturn(1000.0);

        double resultado = new ConversionDolar(cotizacion).convertir(5000);

        assertEquals(5.0, resultado);
        verify(cotizacion, times(1)).obtenerCotizacion(Moneda.DOLAR);
    }

    @Test
    void convierteAEurosConCotizacionSimulada() {
        when(cotizacion.obtenerCotizacion(Moneda.EURO)).thenReturn(2000.0);

        assertEquals(1.5, new ConversionEuro(cotizacion).convertir(3000));
        verify(cotizacion).obtenerCotizacion(Moneda.EURO);
    }

    @Test
    void montoInvalidoNoConsultaLaCotizacion() {
        Conversion conversion = new ConversionDolar(cotizacion);

        assertThrows(IllegalArgumentException.class, () -> conversion.convertir(-10));

        // Se valida antes de pedir el tipo de cambio.
        verifyNoInteractions(cotizacion);
    }

    @Test
    void propagaLaExcepcionDeCotizacion() {
        when(cotizacion.obtenerCotizacion(Moneda.DOLAR))
                .thenThrow(new IllegalStateException("Sin cotización"));
        Conversion conversion = new ConversionDolar(cotizacion);

        assertThrows(IllegalStateException.class, () -> conversion.convertir(100));
    }
}