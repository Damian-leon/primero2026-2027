import java.util.Scanner;
public class algoritmo623 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, consumo;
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
            menor = 1000;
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
                menorGru = 1000;
                System.out.println("Grupo " + gru);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese consumo en kWh: ");
                    consumo = sc.nextInt();
                    while (consumo < 1 || consumo > 1000) {
                        System.out.println("Dato inválido, el consumo debe estar entre 1 y 1000");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        consumo = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + consumo;
                    sumaGeneral = sumaGeneral + consumo;

                    if (consumo > mayor) {
                        mayor = consumo;
                    }
                    if (consumo < menor) {
                        menor = consumo;
                    }
                    if (consumo > mayorGru) {
                        mayorGru = consumo;
                    }
                    if (consumo < menorGru) {
                        menorGru = consumo;
                    }
                    if (consumo >= 700) {
                        System.out.println("Consumo elevado");
                    }
                    if (consumo >= 200) {
                        estado = "Normal";
                    } else {
                        estado = "Bajo";
                    }
                    if (consumo >= 800) {
                        nivel = "Muy alto";
                    } else if (consumo >= 500) {
                        nivel = "Alto";
                    } else if (consumo >= 200) {
                        nivel = "Medio";
                    } else {
                        nivel = "Bajo";
                    }
                    if (consumo >= 500) {
                        if (consumo >= 900) {
                            System.out.println("Posible sobrecarga");
                        } else {
                            System.out.println("Consumo alto normal");
                        }
                    } else {
                        if (consumo < 20) {
                            System.out.println("Consumo mínimo");
                        } else {
                            System.out.println("Consumo regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + consumo + " kWh | " + estado + " | " + nivel);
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

            if (promedio >= 800) {
                nivelFinal = "Muy alto";
            } else if (promedio >= 500) {
                nivelFinal = "Alto";
            } else if (promedio >= 200) {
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
