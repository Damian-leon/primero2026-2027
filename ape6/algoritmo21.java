import java.util.Scanner;
public class algoritmo21 {
    public static void main(String[] args) {
        int a;
        double cos;
        double rad;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero entero: ");
        a = sc.nextInt();
         boolean esPositivo = a > 0;
        boolean esNegativo = a < 0;
        boolean esCero = a == 0;
        if (esPositivo) {
            System.out.println("El número es POSITIVO.");
        } else if (esNegativo) {
            System.out.println("El número es NEGATIVO.");
        } else {
            System.out.println("El número es CERO.");
        }

        rad = Math.toRadians(a);
        cos = Math.cos(rad);

        System.out.printf("Coseno de %d° = %.4f%n", a, cos);
        System.out.println("Operación realizada: comparación relacional (>, <, ==) " + "y cálculo del coseno.");
        sc.close();
    }
}
