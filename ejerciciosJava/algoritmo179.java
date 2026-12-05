import java.util.Scanner;
public class algoritmo179 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantParticipantes, par, reg, puntos;
        int validos, rechazados, totalProcesado;
        int sumaGeneral, mayor, menor;
        int sumaPar, validosPar, mayorPar, menorPar;
        double promedio, promedioPar;
        String nivel, nivelFinal, estado;
        char repetir;
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 100;

            System.out.print("Ingrese la cantidad de participantes: ");
            cantParticipantes = sc.nextInt();
            while (cantParticipantes <= 0) {
                System.out.print("Debe ser mayor que 0. Intente de nuevo: ");
                cantParticipantes = sc.nextInt();
            }
            for (par = 1; par <= cantParticipantes; par++) {
                sumaPar = 0;
                validosPar = 0;
                mayorPar = 0;
                menorPar = 100;
                System.out.println("Participante " + par);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Participante " + par + " - Registro " + reg + ": ingrese nivel alcanzado en puntos: ");
                    puntos = sc.nextInt();

                    while (puntos < 0 || puntos > 100) {
                        System.out.println("Dato inválido, el nivel debe estar entre 0 y 100");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        puntos = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosPar = validosPar + 1;
                    sumaPar = sumaPar + puntos;
                    sumaGeneral = sumaGeneral + puntos;
                    if (puntos > mayor) {
                        mayor = puntos;
                    }
                    if (puntos < menor) {
                        menor = puntos;
                    }
                    if (puntos > mayorPar) {
                        mayorPar = puntos;
                    }
                    if (puntos < menorPar) {
                        menorPar = puntos;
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
                promedioPar = (double) sumaPar / validosPar;
                System.out.println("--- Resultados del participante " + par + " ---");
                System.out.println("Válidos: " + validosPar);
                System.out.println("Promedio: " + promedioPar);
                System.out.println("Mayor: " + mayorPar);
                System.out.println("Menor: " + menorPar);
            }
            totalProcesado = validos + rechazados;
            promedio = (double) sumaGeneral / validos;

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