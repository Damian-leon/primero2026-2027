import java.util.Scanner;
public class algoritmo172 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantLectores, lec, reg, libros;
        int validos, rechazados, totalProcesado;
        int sumaGeneral, mayor, menor;
        int sumaLec, validosLec, mayorLec, menorLec;
        double promedio, promedioLec;
        String nivel, estado;
        char repetir;
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 30;

            System.out.print("Ingrese la cantidad de lectores: ");
            cantLectores = sc.nextInt();
            while (cantLectores <= 0) {
                System.out.print("Debe ser mayor que 0. Intente de nuevo: ");
                cantLectores = sc.nextInt();
            }
            for (lec = 1; lec <= cantLectores; lec++) {
                sumaLec = 0;
                validosLec = 0;
                mayorLec = 0;
                menorLec = 30;
                System.out.println("Lector " + lec);

                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Lector " + lec + " - Registro " + reg + ": ingrese libros prestados: ");
                    libros = sc.nextInt();

                    while (libros < 0 || libros > 30) {
                        System.out.println("Dato inválido, los libros deben estar entre 0 y 30");
                        rechazados = rechazados + 1;
                        System.out.print("Ingrese nuevamente: ");
                        libros = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosLec = validosLec + 1;
                    sumaLec = sumaLec + libros;
                    sumaGeneral = sumaGeneral + libros;

                    if (libros > mayor) {
                        mayor = libros;
                    }
                    if (libros < menor) {
                        menor = libros;
                    }
                    if (libros > mayorLec) {
                        mayorLec = libros;
                    }
                    if (libros < menorLec) {
                        menorLec = libros;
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
                promedioLec = (double) sumaLec / validosLec;
                System.out.println("--- Resultados del lector " + lec + " ---");
                System.out.println("Válidos: " + validosLec);
                System.out.println("Promedio: " + promedioLec);
                System.out.println("Mayor: " + mayorLec);
                System.out.println("Menor: " + menorLec);
            }
            totalProcesado = validos + rechazados;
            promedio = (double) sumaGeneral / validos;
            if (promedio >= 20) {
                nivel = "Muy alto";
            } else if (promedio >= 10) {
                nivel = "Alto";
            } else if (promedio >= 5) {
                nivel = "Medio";
            } else {
                nivel = "Bajo";
            }
            System.out.println("--- INFORME FINAL ---");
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
