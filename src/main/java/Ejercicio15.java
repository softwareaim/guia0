import java.util.Scanner;

public class Ejercicio15 {
    /**
     * 15. Realizar un programa que lea un número entero N de 5 cifras y muestre
     * las cifras que ocupan posiciones impares.
     */
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Introduce un número de 5 cifras: ");
        String numero = scn.next();

        if(numero.strip().length() == 5 && numero.matches("\\d+")){
            for (int i = 0; i < numero.length() ; i++) {
                if((i+1) % 2 != 0){
                    System.out.println(numero.charAt(i));
                }
            }

        }else{
            System.out.println(numero + " contiene caracters o no es 5 cifras");
        }


    }
}
