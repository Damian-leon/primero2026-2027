import java.util.Scanner;
public class algoritmo626 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, noches;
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
            menor = 30;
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
                menorGru = 30;
                System.out.println("Grupo " + gru);
                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese noches reservadas: ");
                    noches = sc.nextInt();
                    while (noches < 1 || noches > 30) {
                        System.out.println("Dato inválido, las noches deben estar entre 1 y 30");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        noches = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + noches;
                    sumaGeneral = sumaGeneral + noches;
                    if (noches > mayor) {
                        mayor = noches;
                    }
                    if (noches < menor) {
                        menor = noches;
                    }
                    if (noches > mayorGru) {
                        mayorGru = noches;
                    }
                    if (noches < menorGru) {
                        menorGru = noches;
                    }
                    if (noches >= 21) {
                        System.out.println("Estancia prolongada");
                    }
                    if (noches >= 7) {
                        estado = "Reserva extendida";
                    } else {
                        estado = "Reserva estándar";
                    }
                    if (noches >= 21) {
                        nivel = "Muy larga";
                    } else if (noches >= 14) {
                        nivel = "Larga";
                    } else if (noches >= 7) {
                        nivel = "Media";
                    } else {
                        nivel = "Corta";
                    }
                    if (noches >= 14) {
                        if (noches >= 28) {
                            System.out.println("Reserva mensual");
                        } else {
                            System.out.println("Reserva larga normal");
                        }
                    } else {
                        if (noches == 1) {
                            System.out.println("Estancia de una noche");
                        } else {
                            System.out.println("Reserva regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + noches + " noches | " + estado + " | " + nivel);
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

            if (promedio >= 21) {
                nivelFinal = "Muy larga";
            } else if (promedio >= 14) {
                nivelFinal = "Larga";
            } else if (promedio >= 7) {
                nivelFinal = "Media";
            } else {
                nivelFinal = "Corta";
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
