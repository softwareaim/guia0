import java.util.Scanner;

public class Ejercicio11 {
    /**
     * 11. Realizar un programa que pase una velocidad en Km/h a m/s. La
     * velocidad se lee por teclado. Cálculo: velocidadMS = velocidadKm * 1000 /
     * 3600;
     */

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese una velocidad Km/h");
        int kmH = scn.nextInt();
        double mS = (double) (kmH * 1000) / 3600;
        System.out.println("Velocidad en m/s " + mS );
    }
}
