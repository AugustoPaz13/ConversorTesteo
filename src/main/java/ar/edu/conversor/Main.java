package ar.edu.conversor;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        ConversorFacade conversor = new ConversorFacade();

        System.out.print("Monto en pesos: ");
        double pesos = scanner.nextDouble();
        System.out.print("Convertir a (1 = Dólar, 2 = Euro): ");
        Moneda moneda = scanner.nextInt() == 1 ? Moneda.DOLAR : Moneda.EURO;

        try {
            double resultado = conversor.convertir(pesos, moneda);
            System.out.printf(Locale.US, "%.2f pesos = %.2f %s%n", pesos, resultado, moneda);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}