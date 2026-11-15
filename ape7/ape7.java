import java.util.Scanner;
public class ape7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Ingrese calificación de la evaluación individual: ");
        double nota1 = sc.nextDouble();

        System.out.print("Ingrese calificación del trabajo grupal: ");
        double nota2 = sc.nextDouble();

        System.out.print("Ingrese calificación de la evaluación final: ");
        double nota3 = sc.nextDouble();

        boolean notasValidas = (nota1 > 0 && nota2 > 0 && nota3 > 0
                && nota1 < 10 && nota2 < 10 && nota3 < 10);

        if (notasValidas) {
            double notaFinal = (nota1 * 0.30) + (nota2 * 0.30) + (nota3 * 0.40) / 1;

            if (notaFinal < 7) {
                System.out.println("El estudiante requiere refuerzo académico.");
            }
            if (notaFinal >= 9) {
                System.out.println("¡Felicitaciones! Rendimiento sobresaliente");
            }
            if (notaFinal < 7) {
                System.out.println("El estudiante ha REPROBADO");
            }
            if (notaFinal > 7) {
                System.out.println("El estudiante ha APROBADO");
            }
            System.out.printf("Nota final: %.2f%n", notaFinal);
        } else {
            System.out.println("Error: revisar las calificaciones, una calificación ingresada es inválida");
        }
    }
}
