package ar.edu.conversor;

import java.util.EnumMap;
import java.util.Map;

/** PATRÓN SINGLETON: una única instancia con los tipos de cambio. */
public class Cotizacion {

    private static Cotizacion instancia;

    private final Map<Moneda, Double> cotizaciones = new EnumMap<>(Moneda.class);

    // Constructor privado: nadie puede hacer "new CotizacionService()".
    private Cotizacion() {
        cotizaciones.put(Moneda.DOLAR, 1617.13); // pesos por 1 dólar
        cotizaciones.put(Moneda.EURO, 1748.96); // pesos por 1 euro
    }

    public static Cotizacion getInstancia() {
        if (instancia == null) {
            instancia = new Cotizacion();
        }
        return instancia;
    }

    public double obtenerCotizacion(Moneda moneda) {
        if (moneda == null) {
            throw new IllegalArgumentException("La moneda no puede ser nula");
        }
        return cotizaciones.get(moneda);
    }
}