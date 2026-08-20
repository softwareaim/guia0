import java.util.Scanner;

public class Ejercicio10 {
    /**
     * 10. Realizar un programa que lee por teclado el valor del radio de una
     * circunferencia, calcula y muestra por pantalla la longitud y el área de la
     * circunferencia. Cálculo de longitud: 2 * PI * radio, cálculo de área: PI *
     * radio^2. Para este ejercicio averiguar sobre la clase Math.
     */

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un valor del radio de una circunferencia:");
        Double radio = scn.nextDouble();

        StringBuilder sb = new StringBuilder();
        sb.append("Longitud: ").append(2 * radio)
                .append( "Area: ").append(Math.PI * Math.pow(radio,2));

        System.out.println(sb);


    }
}
