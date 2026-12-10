package util;

import java.io.BufferedReader;
import java.time.DateTimeException;
import java.time.LocalDate;

public class LectorConsola {
    public static String pedirTexto(String mensaje, BufferedReader save) throws Exception {
        System.out.printf("%s", mensaje);
        String dar = save.readLine();
        return dar;
    }

    public static String pedirSiNo(String mensaje, BufferedReader save) throws Exception {
        String respuesta;
        do {
            System.out.printf("%s", mensaje);
            respuesta = save.readLine();
            if (!respuesta.equalsIgnoreCase("si") && !respuesta.equalsIgnoreCase("no")) {
                System.out.printf("%sResponde 'si' o 'no'.%s%n", Constantes.ROJO, Constantes.RESET);
            }
        } while (!respuesta.equalsIgnoreCase("si") && !respuesta.equalsIgnoreCase("no"));
        return respuesta;
    }

    public static LocalDate pedirFecha(String mensaje, BufferedReader save) throws Exception {
        System.out.printf("%s%n", mensaje);
        while (true) {
            int anho = pedirEntero(save, "Tu año: ", 1900, 2026);
            int mes = pedirEntero(save, "Tu mes: ", 1, 12);
            int dia = pedirEntero(save, "Tu día: ", 1, 31);
            try {
                return LocalDate.of(anho, mes, dia);
            } catch (DateTimeException e) {
                System.out.printf("%sFecha no válida para ese mes/año. Inténtalo de nuevo.%s%n",
                        Constantes.ROJO, Constantes.RESET);
            }
        }
    }

    public static double pedirDecimal(BufferedReader save, String mensaje, int min, int max) throws Exception {
        double eleccion = 0;
        boolean salir = false;
        do {
            System.out.printf("%s", mensaje);
            try {
                eleccion = Double.parseDouble(save.readLine());
                if (eleccion < min || eleccion > max) {
                    System.out.printf("%sIntroduce un número entre %d y %d.%s%n",
                            Constantes.ROJO, min, max, Constantes.RESET);
                } else {
                    salir = true;
                }
            } catch (NumberFormatException e) {
                System.out.printf("%sEntrada no válida. Introduce un número.%s%n",
                        Constantes.ROJO, Constantes.RESET);
            }
        } while (!salir);
        return eleccion;
    }

    public static int pedirEntero(BufferedReader save, String mensaje, int min, int max) throws Exception {
        int eleccion = 0;
        boolean salir = false;
        do {
            System.out.printf("%s", mensaje);
            try {
                eleccion = Integer.parseInt(save.readLine());
                if (eleccion < min || eleccion > max) {
                    System.out.printf("%sIntroduce un número entre %d y %d.%s%n",
                            Constantes.ROJO, min, max, Constantes.RESET);
                } else {
                    salir = true;
                }
            } catch (NumberFormatException e) {
                System.out.printf("%sEntrada no válida. Introduce un número entero.%s%n",
                        Constantes.ROJO, Constantes.RESET);
            }
        } while (!salir);
        return eleccion;
    }
}
