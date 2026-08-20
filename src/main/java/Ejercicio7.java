import java.util.Scanner;

public class Ejercicio7 {
    /**
     * 7. Realizar un programa Java que encuentre el valor ASCII de un carácter.
     * Para ello, vamos a pedir un String al usuario y leer solo el primer carácter,
     * esto lo lograremos con: char caracter = scanner.next().charAt(0);
     */
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un caracter: ");
        char caracter = scn.next().charAt(0);
        System.out.println("Valor ASCII : " + (int) caracter);
    }
}
