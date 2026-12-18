package util;

import java.util.Scanner;

public class LectorConsola extends Colores {

    public static int pedirEntero(Scanner teclado, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim();

            if (entrada.matches("[0-9]{1,9}")) { // solo dígitos
                int valor = Integer.parseInt(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            }
            System.out.println(ROJO + "Error: introduce un número entre " + min + " y " + max + "." + RESET);
        }
    }

    public static double pedirDecimal(Scanner teclado, String mensaje, double min, double max) {
        while (true) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim().replace(',', '.');

            if (entrada.matches("[0-9]+(\\.[0-9]+)?")) { // número, con o sin decimales
                double valor = Double.parseDouble(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            }
            System.out.println(ROJO + "Error: introduce un valor entre " + min + " y " + max + "." + RESET);
        }
    }

    public static String pedirTexto(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String cadena = teclado.nextLine().trim();

            if (cadena.length() > 0) {
                return cadena;
            }
            System.out.println(ROJO + "Error: entrada vacía. Inténtalo de nuevo." + RESET);
        }
    }
}
