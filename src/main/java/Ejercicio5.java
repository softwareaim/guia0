import java.util.Scanner;

public class Ejercicio5 {
    /**
     * 5. Realizar un programa Java que declare una variable A de tipo entero,
     * y le asigne un valor. A continuación mostrar un mensaje indicando si A
     * es par o impar.
     */
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un numero:");
        int a = scn.nextInt();
        String paridad = a % 2 != 0 ? "Impar" : "Par";
        System.out.println("a es " + paridad);
    }
}
