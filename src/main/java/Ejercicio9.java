import java.util.Scanner;

public class Ejercicio9 {
    /**
     *9. Realizar un programa Java que lea un nombre y muestre por pantalla:
     * “Buenos días, {NOMBRE}”.
     *
     */

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un numero:");
        String nombre = scn.nextLine();

        System.out.println("Buenos dias: " + nombre);
    }
}
