import java.util.Scanner;
public class algoritmo622 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cantGrupos, gru, reg, libros;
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
                    System.out.print("Grupo " + gru + " - Registro " + reg + ": ingrese libros prestados: ");
                    libros = sc.nextInt();

                    while (libros < 0 || libros > 30) {
                        System.out.println("Dato inválido, los libros deben estar entre 0 y 30");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        libros = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosGru = validosGru + 1;
                    sumaGru = sumaGru + libros;
                    sumaGeneral = sumaGeneral + libros;

                    if (libros > mayor) {
                        mayor = libros;
                    }
                    if (libros < menor) {
                        menor = libros;
                    }
                    if (libros > mayorGru) {
                        mayorGru = libros;
                    }
                    if (libros < menorGru) {
                        menorGru = libros;
                    }

                    if (libros >= 20) {
                        System.out.println("Lector con préstamo elevado");
                    }

                    if (libros >= 5) {
                        estado = "Activo";
                    } else {
                        estado = "Poco activo";
                    }
                    if (libros >= 20) {
                        nivel = "Muy alto";
                    } else if (libros >= 10) {
                        nivel = "Alto";
                    } else if (libros >= 5) {
                        nivel = "Medio";
                    } else {
                        nivel = "Bajo";
                    }
                    if (libros >= 10) {
                        if (libros >= 25) {
                            System.out.println("Cerca del límite de préstamos");
                        } else {
                            System.out.println("Préstamo alto normal");
                        }
                    } else {
                        if (libros == 0) {
                            System.out.println("Sin préstamos");
                        } else {
                            System.out.println("Préstamo regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + libros + " libros | " + estado + " | " + nivel);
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

            if (promedio >= 20) {
                nivelFinal = "Muy alto";
            } else if (promedio >= 10) {
                nivelFinal = "Alto";
            } else if (promedio >= 5) {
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