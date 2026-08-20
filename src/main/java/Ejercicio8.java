import java.util.Scanner;

public class Ejercicio8 {
    /**
     *8. Realizar un programa Java que declare una variable C de tipo entero y le
     * asigne un valor elegido por el usuario. A continuación mostrar un mensaje
     * indicando si el valor de C es positivo o negativo, si es par o impar, si es
     * múltiplo de 5, si es múltiplo de 10 y si es mayor o menor que 100.
     *
     */

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un numero:");
        int c = scn.nextInt();

        StringBuilder sb = new StringBuilder();
        sb.append(c == 0 ? "Neutro, " : c > 0 ? "Positivo, " : "Negativo, ")
                .append(c % 2 != 0 ? "Impar, " : "Par, ")
                .append(c % 5 == 0 ? "Es multimplo de cinco, " : "No es multiplo de cinco, ")
                .append(c % 10 == 0 ? "Es multimplo de 10, " : "No es multiplo de 10, ")
                .append(c != 100 ? c > 100 ? "Es mayor q 100 ":"Es menor que 100" : "Es igual a 100");

        System.out.println(sb);

    }
}
