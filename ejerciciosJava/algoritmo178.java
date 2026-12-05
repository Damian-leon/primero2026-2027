import java.util.Scanner;
public class algoritmo178 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantFacturas, fac, reg, importe;
        int validos, rechazados, totalProcesado;
        int sumaGeneral, mayor, menor;
        int sumaFac, validosFac, mayorFac, menorFac;
        double promedio, promedioFac;
        String nivel, nivelFinal, estado;
        char repetir;
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 10000;

            System.out.print("Ingrese la cantidad de facturas: ");
            cantFacturas = sc.nextInt();
            while (cantFacturas <= 0) {
                System.out.print("Debe ser mayor que 0. Intente de nuevo: ");
                cantFacturas = sc.nextInt();
            }
            for (fac = 1; fac <= cantFacturas; fac++) {
                sumaFac = 0;
                validosFac = 0;
                mayorFac = 0;
                menorFac = 10000;
                System.out.println("Factura " + fac);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Factura " + fac + " - Registro " + reg + ": ingrese importe en dólares: ");
                    importe = sc.nextInt();

                    while (importe < 1 || importe > 10000) {
                        System.out.println("Dato inválido, el importe debe estar entre 1 y 10000");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        importe = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosFac = validosFac + 1;
                    sumaFac = sumaFac + importe;
                    sumaGeneral = sumaGeneral + importe;

                    if (importe > mayor) {
                        mayor = importe;
                    }
                    if (importe < menor) {
                        menor = importe;
                    }
                    if (importe > mayorFac) {
                        mayorFac = importe;
                    }
                    if (importe < menorFac) {
                        menorFac = importe;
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
                promedioFac = (double) sumaFac / validosFac;
                System.out.println("--- Resultados de la factura " + fac + " ---");
                System.out.println("Válidos: " + validosFac);
                System.out.println("Promedio: " + promedioFac);
                System.out.println("Mayor: " + mayorFac);
                System.out.println("Menor: " + menorFac);
            }
            totalProcesado = validos + rechazados;
            promedio = (double) sumaGeneral / validos;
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