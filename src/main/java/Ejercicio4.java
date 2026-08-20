public class Ejercicio4 {
    /**
     *
     * 4. Realizar un programa Java que declare cuatro variables enteras A, B, C y D
     * y se le asigne un valor a cada una. A continuación realiza las instrucciones
     * necesarias para que: B tome el valor de C, C tome el valor de A, A tome el
     * valor de D, D tome el valor de B.
     *
     *
     */
    public static void main(String[] args) {
        int a = 3, b =6, c=2, d=8;
        int aux;
        aux = b;

        b=c;
        c=a;
        a=d;
        d=aux;



    }
}
