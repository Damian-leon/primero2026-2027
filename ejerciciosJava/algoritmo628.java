import java.util.Scanner;
public class algoritmo628 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, importe;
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
            menor = 10000;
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
                menorGru = 10000;
                System.out.println("Grupo " + gru);
                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese importe en dólares: ");
                    importe = sc.nextInt();

                    while (importe < 1 || importe > 10000) {
                        System.out.println("Dato inválido, el importe debe estar entre 1 y 10000");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        importe = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + importe;
                    sumaGeneral = sumaGeneral + importe;
                    if (importe > mayor) {
                        mayor = importe;
                    }
                    if (importe < menor) {
                        menor = importe;
                    }
                    if (importe > mayorGru) {
                        mayorGru = importe;
                    }
                    if (importe < menorGru) {
                        menorGru = importe;
                    }
                    if (importe >= 8000) {
                        System.out.println("Factura de monto elevado");
                    }
                    if (importe >= 1000) {
                        estado = "Importe significativo";
                    } else {
                        estado = "Importe menor";
                    }
                    if (importe >= 8000) {
                        nivel = "Muy alto";
                    } else if (importe >= 5000) {
                        nivel = "Alto";
                    } else if (importe >= 1000) {
                        nivel = "Medio";
                    } else {
                        nivel = "Bajo";
                    }
                    if (importe >= 5000) {
                        if (importe >= 9000) {
                            System.out.println("Requiere revisión especial");
                        } else {
                            System.out.println("Importe alto normal");
                        }
                    } else {
                        if (importe < 50) {
                            System.out.println("Importe mínimo");
                        } else {
                            System.out.println("Importe regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": $" + importe + " | " + estado + " | " + nivel);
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
            if (promedio >= 8000) {
                nivelFinal = "Muy alto";
            } else if (promedio >= 5000) {
                nivelFinal = "Alto";
            } else if (promedio >= 1000) {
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