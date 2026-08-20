import java.util.Scanner;

public class Ejercicio3 {
    /**
     3. Realizar un programa Java que declare una variable entera N y se le asigne
     un valor elegido por el usuario. A continuación escribe las instrucciones para
     que el programa realice lo siguiente: incrementar N en 77, reducir su valor a 3,
     duplicar su valor.

     */
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese un valor para n");
        int n = scn.nextInt();
        n += 77;
        System.out.println(" Incrementar en 77 resultado = " + n);

        n -=3;
        System.out.println("Valor reducir si valor a 3 " + Math.min(n,3));
    }
}
