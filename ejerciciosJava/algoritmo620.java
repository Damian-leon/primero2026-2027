import java.util.Scanner;
public class algoritmo620 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, produccion;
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
            menor = 2000;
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
                menorGru = 2000;
                System.out.println("Grupo " + gru);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese producción en unidades: ");
                    produccion = sc.nextInt();

                    while (produccion < 10 || produccion > 2000) {
                        System.out.println("Dato inválido, la producción debe estar entre 10 y 2000");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        produccion = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + produccion;
                    sumaGeneral = sumaGeneral + produccion;

                    if (produccion > mayor) {
                        mayor = produccion;
                    }
                    if (produccion < menor) {
                        menor = produccion;
                    }
                    if (produccion > mayorGru) {
                        mayorGru = produccion;
                    }
                    if (produccion < menorGru) {
                        menorGru = produccion;
                    }

                    if (produccion >= 1500) {
                        System.out.println("Producción sobresaliente");
                    }

                    if (produccion >= 500) {
                        estado = "Aceptable";
                    } else {
                        estado = "Baja";
                    }

                    if (produccion >= 1500) {
                        nivel = "Excelente";
                    } else if (produccion >= 1000) {
                        nivel = "Alto";
                    } else if (produccion >= 500) {
                        nivel = "Medio";
                    } else {
                        nivel = "Bajo";
                    }
                    if (produccion >= 1000) {
                        if (produccion >= 1800) {
                            System.out.println("Récord de producción");
                        } else {
                            System.out.println("Producción alta normal");
                        }
                    } else {
                        if (produccion < 100) {
                            System.out.println("Alerta: producción crítica");
                        } else {
                            System.out.println("Producción regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + produccion + " unidades | " + estado + " | " + nivel);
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

            if (promedio >= 1500) {
                nivelFinal = "Excelente";
            } else if (promedio >= 1000) {
                nivelFinal = "Alto";
            } else if (promedio >= 500) {
                nivelFinal = "Medio";
            } else {
                nivelFinal = "Bajo";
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
