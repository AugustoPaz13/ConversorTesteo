package ar.edu.conversor;

public class ConversionDolar extends Conversion {

    public ConversionDolar(Cotizacion cotizacion) {
        super(cotizacion);
    }

    @Override
    protected Moneda getMoneda() {
        return Moneda.DOLAR;
    }
}