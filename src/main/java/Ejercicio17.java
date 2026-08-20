import java.sql.SQLOutput;
import java.util.Scanner;

public class Ejercicio17
/**
 * 17. Realizar un programa Java que pida por teclado el nombre, edad y
 * salario de una persona, y muestra el salario dependiendo de:
 * ● Si es menor de 16 no tiene edad para trabajar
 * ● Entre 19 y 50 años el salario es un 5 por ciento más
 * ● Entre 51 y 60 años el salario es un 10 por ciento más
 * ● Si es mayor de 60 el salario es un 15 por ciento más
 */
{ //TODO FALTA TERMINAR entre 16 y 18 años
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la edad");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese el salario: ");
        double salario = scanner.nextDouble();

        String resultado = edad >= 19 && edad <= 50 ? String.valueOf((salario * 0.05) + salario)
                : edad >= 51 && edad <= 60 ?  String.valueOf((salario * 0.1) + salario)
                : edad > 60 ? String.valueOf((salario * 0.15) + salario) : "No tiene edad para trabajar" ;
        System.out.println(resultado);
    }
}
