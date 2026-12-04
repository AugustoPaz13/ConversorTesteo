package ar.edu.conversor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ConversorFacadeMockTest {

    @Mock
    Cotizacion cotizacion;

    @Test
    void usaLaCotizacionDelDolarSoloParaDolares() {
        when(cotizacion.obtenerCotizacion(Moneda.DOLAR)).thenReturn(1500.0);

        double resultado = new ConversorFacade(cotizacion).convertir(3000, Moneda.DOLAR);

        assertEquals(2.0, resultado);
        verify(cotizacion).obtenerCotizacion(Moneda.DOLAR);
        verify(cotizacion, never()).obtenerCotizacion(Moneda.EURO);
    }

    @Test
    void usaLaCotizacionDelEuroSoloParaEuros() {
        when(cotizacion.obtenerCotizacion(Moneda.EURO)).thenReturn(1500.0);

        double resultado = new ConversorFacade(cotizacion).convertir(3000, Moneda.EURO);

        assertEquals(2.0, resultado);
        verify(cotizacion).obtenerCotizacion(Moneda.EURO);
        verify(cotizacion, never()).obtenerCotizacion(Moneda.DOLAR);
    }

    @Test
    void monedaNulaNoConsultaLaCotizacion() {
        ConversorFacade facade = new ConversorFacade(cotizacion);

        assertThrows(IllegalArgumentException.class, () -> facade.convertir(100, null));
        verifyNoInteractions(cotizacion);
    }
}