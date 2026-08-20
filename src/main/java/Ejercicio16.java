import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Ejercicio16 {
    /**
     * 16. Realizar un programa que lea tres números enteros H, M, S que
     * contienen hora, minutos y segundos respectivamente, y comprueba si la
     * hora que indican es una hora válida
     *
     */

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        String h,m,s = "";
        System.out.println("Ingrese un valor para Hora: ");
        h = scn.nextLine();

        System.out.println("Ingrese un valor para Minutos: ");
        m = scn.nextLine();

        System.out.println("Ingrese un valor para Segundos: ");
        s = scn.nextLine();

        System.out.println("Hora valida: "+ isValidHour(h+":"+m+":"+s,"HH:mm:ss"));


    }

    public static boolean isValidHour (String texto, String formato){
        try{
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formato);
        LocalTime localTime = LocalTime.parse(texto, formatter);
        return true;
    } catch (DateTimeParseException e) {
            e.printStackTrace();
            return false;
        }
    }

}
