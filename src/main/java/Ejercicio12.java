import java.util.Scanner;

public class Ejercicio12
{
    /**
     * 12. Realizar un programa que lea la longitud de los catetos de un triángulo
     * rectángulo y calcule la longitud de la hipotenusa según el teorema de
     * Pitágoras
     */
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese La longuitud de un cateto A: ");
        double catetoA = scn.nextDouble();
        System.out.println("Ingrese La longuitud de un cateto B: ");
        double catetoB = scn.nextDouble();

        double hipotenusa = Math.sqrt(Math.pow(catetoA,2) + Math.pow(catetoB,2));
        System.out.println("Longitud de la hipotenusa : " + hipotenusa);

    }
}
