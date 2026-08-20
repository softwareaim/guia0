import java.util.Scanner;

public class Ejercicio14 {
    /**
     * 14. Realizar un programa que lee un número de 3 cifras y muestra sus
     * cifras por separado.
     */

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce un número de 3 cifras: ");
        int numero = teclado.nextInt();


        int centenas = numero / 100;
        int decenas = (numero / 10) % 10;
        int unidades = numero % 10;

        System.out.println("Centenas: " + centenas);
        System.out.println("Decenas: " + decenas);
        System.out.println("Unidades: " + unidades);

        teclado.close();
    }
}
