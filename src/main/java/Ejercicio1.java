public class Ejercicio1 {

    /*
        1. Realizar un programa Java que realice lo siguiente: declarar una variable
            numN de tipo int, una variable numA de tipo double y una variable numC de
            tipo char y asigna a cada una un valor. A continuación muestra por pantalla:
            El valor de cada variable, la suma de numN + numA, la diferencia de numA -
            numN, el valor numérico correspondiente al carácter que contiene la
            variable numC
     */

    public static void main(String[] args) {
        int numN = 19;
        Double numA= 2.0;
        char numC= 'A';

        System.out.println("numN " + numN + " numA " +numA+" numC "+ numC);
        System.out.println("Suma numN + numA: " + (numN + numA));
        System.out.println("Diferencia de de numA - numN: " + (numA - numN));
        System.out.println("numC: " + (int)numC);
    }
}
