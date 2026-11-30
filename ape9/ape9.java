import java.util.Scanner;

public class ape9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double x, y, grados;
        String entradax, entraday, rumbo, letra1, letra2;
        boolean continuar = true;

        System.out.println("---- PROGRAMA PARA CONVERTIR COORDENADAS RECTANGULARES A GEOGRÁFICAS ----");
        while (continuar) {

            System.out.println("Ingrese coordenadas (x, y) o 'salir' para terminar");

            System.out.print("x: ");
            entradax = sc.nextLine();

            if (entradax.equalsIgnoreCase("salir")) {
                continuar = false;
            } else {

                System.out.print("y: ");
                entraday = sc.nextLine();

                if (entraday.equalsIgnoreCase("salir")) {
                    continuar = false;
                } else {

                    x = Double.parseDouble(entradax);
                    y = Double.parseDouble(entraday);

                    if (x == 0 && y == 0) {

                        rumbo = "origen (sin rumbo)";

                    } else if (y == 0) {

                        if (x > 0) {
                            rumbo = "este";
                        } else {
                            rumbo = "oeste";
                        }

                    } else if (x == 0) {

                        if (y > 0) {
                            rumbo = "norte";
                        } else {
                            rumbo = "sur";
                        }

                    } else {

                        grados = Math.atan(Math.abs(x) / Math.abs(y)) * 180 / Math.PI;

                        if (y > 0) {
                            letra1 = "n";
                        } else {
                            letra1 = "s";
                        }

                        if (x > 0) {
                            letra2 = "e";
                        } else {
                            letra2 = "o";
                        }

                        rumbo = letra1 + " " + String.format("%.2f", grados) + "° " + letra2;
                    }

                    System.out.println("--- RESULTADOS ---");
                    System.out.println(x + " ; " + rumbo);
                }
            }
        }

        System.out.println("Programa finalizado");

        sc.close();
    }
}
