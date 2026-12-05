import java.util.Scanner;
public class algoritmo173 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantMedidores, med, reg, consumo;
        int validos, rechazados, totalProcesado;
        int sumaGeneral, mayor, menor;
        int sumaMed, validosMed, mayorMed, menorMed;
        double promedio, promedioMed;
        String nivel, estado;
        char repetir;
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 1000;

            System.out.print("Ingrese la cantidad de medidores: ");
            cantMedidores = sc.nextInt();
            while (cantMedidores <= 0) {
                System.out.print("Debe ser mayor que 0. Intente de nuevo: ");
                cantMedidores = sc.nextInt();
            }
            for (med = 1; med <= cantMedidores; med++) {
                sumaMed = 0;
                validosMed = 0;
                mayorMed = 0;
                menorMed = 1000;
                System.out.println("Medidor " + med);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Medidor " + med + " - Registro " + reg + ": ingrese consumo en kWh: ");
                    consumo = sc.nextInt();

                    while (consumo < 1 || consumo > 1000) {
                        System.out.println("Dato inválido, el consumo debe estar entre 1 y 1000");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        consumo = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosMed = validosMed + 1;
                    sumaMed = sumaMed + consumo;
                    sumaGeneral = sumaGeneral + consumo;
                    if (consumo > mayor) {
                        mayor = consumo;
                    }
                    if (consumo < menor) {
                        menor = consumo;
                    }
                    if (consumo > mayorMed) {
                        mayorMed = consumo;
                    }
                    if (consumo < menorMed) {
                        menorMed = consumo;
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
                promedioMed = (double) sumaMed / validosMed;
                System.out.println("--- Resultados del medidor " + med + " ---");
                System.out.println("Válidos: " + validosMed);
                System.out.println("Promedio: " + promedioMed);
                System.out.println("Mayor: " + mayorMed);
                System.out.println("Menor: " + menorMed);
            }
            totalProcesado = validos + rechazados;
            promedio = (double) sumaGeneral / validos;

            if (promedio >= 800) {
                nivel = "Muy alto";
            } else if (promedio >= 500) {
                nivel = "Alto";
            } else if (promedio >= 200) {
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
