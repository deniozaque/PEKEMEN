import java.io.BufferedReader;
import java.time.LocalDate;

public class LectorConsolo {
    public static String pedirTexto(String mensaje, BufferedReader save)throws Exception{
        System.out.print(mensaje);
        String dar = save.readLine();
        return dar;
    }

    public static LocalDate pedirFecha(String mensaje, BufferedReader save)throws Exception{
    System.out.println(mensaje);
    int anho = pedirEntero(save, "Tu año: ", 1900, 2026);
    int mes = pedirEntero(save, "Tu mes: ", 1, 12);
    int dia = pedirEntero(save, "Tu día: ", 1, 31);
    return LocalDate.of (anho, mes, dia);
    }

    public static double pedirDecimal(BufferedReader save ,String mensaje, int min, int max)throws Exception{
        double elecion;
        boolean salir = false;
        System.out.println(mensaje);
        do {
            elecion = Integer.parseInt(save.readLine());
            if (elecion < min || elecion > max){
                System.out.println(mensaje);
            }else{salir = true;}
        } while (!salir);
        return elecion;
    }

    public static int pedirEntero(BufferedReader save ,String mensaje, int min, int max)throws Exception{
        int elecion;
        boolean salir = false;
        System.out.println(mensaje);
        do {
            elecion = Integer.parseInt(save.readLine());
            if (elecion < min || elecion > max){
                System.out.println(mensaje);
            }else{salir = true;}
        } while (!salir);
        return elecion;
    }
}
