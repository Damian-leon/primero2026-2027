import java.util.Scanner;
public class algoritmo625 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, puntuacion;
        int validos, rechazados, totalProcesado;
        int sumaGeneral, mayor, menor;
        int sumaGru, validosGru, mayorGru, menorGru;
        float promedio, promedioGru;
        String nivel, nivelFinal, estado;
        char repetir;
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 500;
            System.out.print("Ingrese la cantidad de grupos: ");
            cantGrupos = sc.nextInt();
            while (cantGrupos <= 0) {
                System.out.print("Debe ser mayor que 0. Intente de nuevo: ");
                cantGrupos = sc.nextInt();
            }
            for (gru = 1; gru <= cantGrupos; gru++) {
                sumaGru = 0;
                validosGru = 0;
                mayorGru = 0;
                menorGru = 500;
                System.out.println("Grupo " + gru);
                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese puntuación en puntos: ");
                    puntuacion = sc.nextInt();
                    while (puntuacion < 0 || puntuacion > 500) {
                        System.out.println("Dato inválido, la puntuación debe estar entre 0 y 500");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        puntuacion = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + puntuacion;
                    sumaGeneral = sumaGeneral + puntuacion;
                    if (puntuacion > mayor) {
                        mayor = puntuacion;
                    }
                    if (puntuacion < menor) {
                        menor = puntuacion;
                    }
                    if (puntuacion > mayorGru) {
                        mayorGru = puntuacion;
                    }
                    if (puntuacion < menorGru) {
                        menorGru = puntuacion;
                    }

                    if (puntuacion >= 400) {
                        System.out.println("Puntuación sobresaliente");
                    }

                    if (puntuacion >= 200) {
                        estado = "Desempeño aceptable";
                    } else {
                        estado = "Desempeño bajo";
                    }
                    if (puntuacion >= 400) {
                        nivel = "Excelente";
                    } else if (puntuacion >= 300) {
                        nivel = "Muy bueno";
                    } else if (puntuacion >= 150) {
                        nivel = "Regular";
                    } else {
                        nivel = "Deficiente";
                    }
                    if (puntuacion >= 300) {
                        if (puntuacion >= 450) {
                            System.out.println("Marca de élite");
                        } else {
                            System.out.println("Buen rendimiento");
                        }
                    } else {
                        if (puntuacion == 0) {
                            System.out.println("Sin puntos");
                        } else {
                            System.out.println("Rendimiento regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + puntuacion + " puntos | " + estado + " | " + nivel);
                }
                promedioGru = (float) sumaGru / validosGru;
                System.out.println("--- Resultados del grupo " + gru + " ---");
                System.out.println("Válidos: " + validosGru);
                System.out.println("Promedio: " + promedioGru);
                System.out.println("Mayor: " + mayorGru);
                System.out.println("Menor: " + menorGru);
            }
            totalProcesado = validos + rechazados;
            promedio = (float) sumaGeneral / validos;
            if (promedio >= 400) {
                nivelFinal = "Excelente";
            } else if (promedio >= 300) {
                nivelFinal = "Muy bueno";
            } else if (promedio >= 150) {
                nivelFinal = "Regular";
            } else {
                nivelFinal = "Deficiente";
            }
            System.out.println("===== INFORME FINAL =====");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);
            System.out.println("Clasificación final: " + nivelFinal);
            System.out.print("¿Desea repetir la operación? (S/N): ");
            repetir = sc.next().charAt(0);

        } while (repetir == 'S' || repetir == 's');
        sc.close();
    }
}