public class Ejercicio2 {
    /**
     2. Realizar un programa Java que realice lo siguiente: declarar dos variables
        numX y numY de tipo int, dos variables numN y numM de tipo double y
        asigna a cada una un valor. A continuación mostrar por pantalla una serie
        de operaciones entre ellas.
    * */

    public static void main(String[] args) {
        int numX = 2 , numY= 3;
        Double numN = 3.2, numM = 1.5;

        System.out.println("Suma "+ (numX + numY));
        System.out.println("Pow "+Math.pow(numN, numM));
    }
}
