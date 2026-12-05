import java.util.Scanner;
public class algoritmo629 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantGrupos, gru, reg, puntos;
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
            menor = 100;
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
                menorGru = 100;
                System.out.println("Grupo " + gru);
                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese nivel alcanzado en puntos: ");
                    puntos = sc.nextInt();
                    while (puntos < 0 || puntos > 100) {
                        System.out.println("Dato inválido, el nivel debe estar entre 0 y 100");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        puntos = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + puntos;
                    sumaGeneral = sumaGeneral + puntos;
                    if (puntos > mayor) {
                        mayor = puntos;
                    }
                    if (puntos < menor) {
                        menor = puntos;
                    }
                    if (puntos > mayorGru) {
                        mayorGru = puntos;
                    }
                    if (puntos < menorGru) {
                        menorGru = puntos;
                    }
                    if (puntos >= 90) {
                        System.out.println("Resultado sobresaliente");
                    }

                    if (puntos >= 60) {
                        estado = "Aprobado";
                    } else {
                        estado = "Reprobado";
                    }
                    if (puntos >= 90) {
                        nivel = "Excelente";
                    } else if (puntos >= 75) {
                        nivel = "Bueno";
                    } else if (puntos >= 60) {
                        nivel = "Regular";
                    } else {
                        nivel = "Insuficiente";
                    }
                    if (puntos >= 75) {
                        if (puntos >= 95) {
                            System.out.println("Dominio completo");
                        } else {
                            System.out.println("Buen dominio");
                        }
                    } else {
                        if (puntos == 0) {
                            System.out.println("Sin avance");
                        } else {
                            System.out.println("Avance parcial");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + puntos + " puntos | " + estado + " | " + nivel);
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
            if (promedio >= 90) {
                nivelFinal = "Excelente";
            } else if (promedio >= 75) {
                nivelFinal = "Bueno";
            } else if (promedio >= 60) {
                nivelFinal = "Regular";
            } else {
                nivelFinal = "Insuficiente";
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
