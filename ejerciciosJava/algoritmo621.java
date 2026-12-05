import java.util.Scanner;
public class algoritmo621 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, distancia;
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
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese distancia en km: ");
                    distancia = sc.nextInt();

                    while (distancia < 1 || distancia > 500) {
                        System.out.println("Dato inválido, la distancia debe estar entre 1 y 500");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        distancia = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + distancia;
                    sumaGeneral = sumaGeneral + distancia;

                    if (distancia > mayor) {
                        mayor = distancia;
                    }
                    if (distancia < menor) {
                        menor = distancia;
                    }
                    if (distancia > mayorGru) {
                        mayorGru = distancia;
                    }
                    if (distancia < menorGru) {
                        menorGru = distancia;
                    }
                    if (distancia >= 300) {
                        System.out.println("Viaje largo");
                    }
                    if (distancia >= 100) {
                        estado = "Normal";
                    } else {
                        estado = "Corto";
                    }
                    if (distancia >= 400) {
                        nivel = "Muy largo";
                    } else if (distancia >= 250) {
                        nivel = "Largo";
                    } else if (distancia >= 100) {
                        nivel = "Medio";
                    } else {
                        nivel = "Corto";
                    }
                    if (distancia >= 250) {
                        if (distancia >= 450) {
                            System.out.println("Ruta extrema");
                        } else {
                            System.out.println("Ruta larga normal");
                        }
                    } else {
                        if (distancia < 20) {
                            System.out.println("Trayecto mínimo");
                        } else {
                            System.out.println("Ruta regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + distancia + " km | " + estado + " | " + nivel);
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
                nivelFinal = "Muy largo";
            } else if (promedio >= 250) {
                nivelFinal = "Largo";
            } else if (promedio >= 100) {
                nivelFinal = "Medio";
            } else {
                nivelFinal = "Corto";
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