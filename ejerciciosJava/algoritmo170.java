import java.util.Scanner;

public class algoritmo170 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantOperarios, op, reg, produccion;
        int validos, rechazados, totalProcesado;
        int sumaGeneral, mayor, menor;
        int sumaOp, validosOp, mayorOp, menorOp;
        double promedio, promedioOp;
        String nivel, estado;
        char repetir;
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 2000;

            System.out.print("Ingrese la cantidad de operarios: ");
            cantOperarios = sc.nextInt();
            while (cantOperarios <= 0) {
                System.out.print("La cantidad de operarios debe ser mayor que 0. Intente de nuevo: ");
                cantOperarios = sc.nextInt();
            }
            for (op = 1; op <= cantOperarios; op++) {
                sumaOp = 0;
                validosOp = 0;
                mayorOp = 0;
                menorOp = 2000;
                System.out.println("Operario " + op);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Operario " + op + " - Registro " + reg + ": ingrese producción: ");
                    produccion = sc.nextInt();

                    while (produccion < 10 || produccion > 2000) {
                        System.out.println("Dato inválido, la producción debe estar entre 10 y 2000");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        produccion = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosOp = validosOp + 1;
                    sumaOp = sumaOp + produccion;
                    sumaGeneral = sumaGeneral + produccion;

                    if (produccion > mayor) {
                        mayor = produccion;
                    }
                    if (produccion < menor) {
                        menor = produccion;
                    }
                    if (produccion > mayorOp) {
                        mayorOp = produccion;
                    }
                    if (produccion < menorOp) {
                        menorOp = produccion;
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
                    System.out.println("Registro " + reg + ": " + produccion + " | " + estado + " | " + nivel);
                }
                promedioOp = (double) sumaOp / validosOp;
                System.out.println("--- Resultados del operario " + op + " ---");
                System.out.println("Válidos: " + validosOp);
                System.out.println("Promedio: " + promedioOp);
                System.out.println("Mayor: " + mayorOp);
                System.out.println("Menor: " + menorOp);
            }
            totalProcesado = validos + rechazados;
            promedio = (double) sumaGeneral / validos;

            if (promedio >= 1500) {
                nivel = "Excelente";
            } else if (promedio >= 1000) {
                nivel = "Alto";
            } else if (promedio >= 500) {
                nivel = "Medio";
            } else {
                nivel = "Bajo";
            }
            System.out.println("===== INFORME FINAL =====");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);
            System.out.println("Clasificación final: " + nivel);
            System.out.print("¿Desea repetir la operación? (S/N): ");
            repetir = sc.next().charAt(0);
        } while (repetir == 'S' || repetir == 's');
        sc.close();
    }
}
