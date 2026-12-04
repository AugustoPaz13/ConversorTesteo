package ar.edu.conversor;

//PATRÓN TEMPLATE METHOD: convertir() define el esqueleto del algoritmo.
public abstract class Conversion {

    // Relación de USO: la conversión usa a Cotizacion para consultar el tipo de
    // cambio.
    protected final Cotizacion cotizacion;

    protected Conversion(Cotizacion cotizacion) {
        this.cotizacion = cotizacion;
    }

    // Método plantilla: "final" para que las subclases no cambien el orden de los
    // pasos.
    public final double convertir(double pesos) {
        validar(pesos);
        double tipoDeCambio = cotizacion.obtenerCotizacion(getMoneda());
        return redondear(pesos / tipoDeCambio);
    }

    // Paso que varía: lo implementa cada subclase.
    protected abstract Moneda getMoneda();

    // Paso común a todas las subclases.
    private void validar(double pesos) {
        if (pesos <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}