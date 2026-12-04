package ar.edu.conversor;

/**
 * PATRÓN FACADE: interfaz simple para el usuario.
 * Oculta Cotizacion, Conversion y sus subclases: quien la usa solo llama a
 * convertir().
 */
public class ConversorFacade {

    private final Conversion conversionDolar;
    private final Conversion conversionEuro;

    public ConversorFacade() {
        this(Cotizacion.getInstancia());
    }

    public ConversorFacade(Cotizacion cotizacion) {
        this.conversionDolar = new ConversionDolar(cotizacion);
        this.conversionEuro = new ConversionEuro(cotizacion);
    }

    public double convertir(double pesos, Moneda moneda) {
        if (moneda == null) {
            throw new IllegalArgumentException("Debe indicar la moneda destino");
        }
        if (moneda == Moneda.DOLAR) {
            return conversionDolar.convertir(pesos);
        }
        return conversionEuro.convertir(pesos);
    }
}