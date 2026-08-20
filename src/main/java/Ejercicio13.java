import java.util.Scanner;

public class Ejercicio13 {
    /**
     * 13. Realizar un programa que calcula el volumen de una esfera. El valor de
     * radio se debe pedir por teclado. Cálculo: volumen = 4/3 * PI * radio^3
     */
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un valor del radio de una circunferencia:");
        Double radio = scn.nextDouble();
        Double volumen = (4.0 / 3.0) * Math.PI * (Math.pow(radio,3));
        System.out.println("Volumen: " + volumen);
    }
}
