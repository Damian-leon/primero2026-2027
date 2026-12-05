import java.util.Scanner;
public class algoritmo627 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, horas;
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
            menor = 240;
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
                menorGru = 240;
                System.out.println("Grupo " + gru);
                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese horas trabajadas: ");
                    horas = sc.nextInt();
                    while (horas < 0 || horas > 240) {
                        System.out.println("Dato inválido, las horas deben estar entre 0 y 240");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        horas = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + horas;
                    sumaGeneral = sumaGeneral + horas;

                    if (horas > mayor) {
                        mayor = horas;
                    }
                    if (horas < menor) {
                        menor = horas;
                    }
                    if (horas > mayorGru) {
                        mayorGru = horas;
                    }
                    if (horas < menorGru) {
                        menorGru = horas;
                    }
                    if (horas >= 180) {
                        System.out.println("Asistencia sobresaliente");
                    }
                    if (horas >= 120) {
                        estado = "Jornada completa";
                    } else {
                        estado = "Jornada parcial";
                    }
                    if (horas >= 180) {
                        nivel = "Excelente";
                    } else if (horas >= 120) {
                        nivel = "Buena";
                    } else if (horas >= 60) {
                        nivel = "Regular";
                    } else {
                        nivel = "Baja";
                    }
                    if (horas >= 120) {
                        if (horas >= 220) {
                            System.out.println("Posible sobrecarga laboral");
                        } else {
                            System.out.println("Asistencia normal");
                        }
                    } else {
                        if (horas == 0) {
                            System.out.println("Sin asistencia");
                        } else {
                            System.out.println("Asistencia parcial");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + horas + " horas | " + estado + " | " + nivel);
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
            if (promedio >= 180) {
                nivelFinal = "Excelente";
            } else if (promedio >= 120) {
                nivelFinal = "Buena";
            } else if (promedio >= 60) {
                nivelFinal = "Regular";
            } else {
                nivelFinal = "Baja";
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