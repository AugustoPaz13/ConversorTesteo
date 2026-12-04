package ar.edu.conversor;

public class ConversionEuro extends Conversion {

    public ConversionEuro(Cotizacion cotizacion) {
        super(cotizacion);
    }

    @Override
    protected Moneda getMoneda() {
        return Moneda.EURO;
    }
}