import java.util.Scanner;

public class Ejercicio6 {
    /**
     *6. Realizar un programa Java que declare una variable B de tipo entero y
     * asignarle un valor elegido por el usuario. A continuación mostrar un
     * mensaje indicando si el valor de B es positivo o negativo.
     */
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un numero:");
        int b = scn.nextInt();

        String signo = b == 0 ? "Neutro" : b > 0 ? "Positivo" : "Negativo";
        System.out.println("el numero ingresado es " + b + " signo: " + signo);
    }
}
