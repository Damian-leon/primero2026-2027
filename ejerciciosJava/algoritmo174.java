import java.util.Scanner;
public class algoritmo174 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantPacientes, pac, reg, prioridad;
        int validos, rechazados, totalProcesado;
        int sumaGeneral, mayor, menor;
        int sumaPac, validosPac, mayorPac, menorPac;
        double promedio, promedioPac;
        String nivel, estado;
        char repetir;
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 100;

            System.out.print("Ingrese la cantidad de pacientes: ");
            cantPacientes = sc.nextInt();
            while (cantPacientes <= 0) {
                System.out.print("Debe ser mayor que 0. Intente de nuevo: ");
                cantPacientes = sc.nextInt();
            }
            for (pac = 1; pac <= cantPacientes; pac++) {
                sumaPac = 0;
                validosPac = 0;
                mayorPac = 0;
                menorPac = 100;
                System.out.println("Paciente " + pac);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Paciente " + pac + " - Registro " + reg + ": ingrese prioridad en puntos: ");
                    prioridad = sc.nextInt();

                    while (prioridad < 1 || prioridad > 100) {
                        System.out.println("Dato inválido, la prioridad debe estar entre 1 y 100");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        prioridad = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosPac = validosPac + 1;
                    sumaPac = sumaPac + prioridad;
                    sumaGeneral = sumaGeneral + prioridad;
                    if (prioridad > mayor) {
                        mayor = prioridad;
                    }
                    if (prioridad < menor) {
                        menor = prioridad;
                    }
                    if (prioridad > mayorPac) {
                        mayorPac = prioridad;
                    }
                    if (prioridad < menorPac) {
                        menorPac = prioridad;
                    }

                    if (prioridad >= 80) {
                        System.out.println("Prioridad crítica");
                    }
                    if (prioridad >= 40) {
                        estado = "Atención prioritaria";
                    } else {
                        estado = "Atención regular";
                    }
                    if (prioridad >= 80) {
                        nivel = "Crítica";
                    } else if (prioridad >= 60) {
                        nivel = "Alta";
                    } else if (prioridad >= 30) {
                        nivel = "Media";
                    } else {
                        nivel = "Baja";
                    }

                    if (prioridad >= 60) {
                        if (prioridad >= 90) {
                            System.out.println("Atención inmediata");
                        } else {
                            System.out.println("Atención urgente");
                        }
                    } else {
                        if (prioridad < 10) {
                            System.out.println("Control rutinario");
                        } else {
                            System.out.println("Seguimiento normal");
                        }
                    }

                    System.out.println("Registro " + reg + ": " + prioridad + " puntos | " + estado + " | " + nivel);
                }

                promedioPac = (double) sumaPac / validosPac;
                System.out.println("--- Resultados del paciente " + pac + " ---");
                System.out.println("Válidos: " + validosPac);
                System.out.println("Promedio: " + promedioPac);
                System.out.println("Mayor: " + mayorPac);
                System.out.println("Menor: " + menorPac);
            }
            totalProcesado = validos + rechazados;
            promedio = (double) sumaGeneral / validos;

            if (promedio >= 80) {
                nivel = "Crítica";
            } else if (promedio >= 60) {
                nivel = "Alta";
            } else if (promedio >= 30) {
                nivel = "Media";
            } else {
                nivel = "Baja";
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