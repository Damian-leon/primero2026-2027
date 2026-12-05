import java.util.Scanner;
public class algoritmo171 {    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantConductores = 0, con = 0, reg = 0, distancia = 0, validos = 0, rechazados = 0, totalProcesado = 0;
        int sumaGeneral= 0, mayor = 0, menor = 0, sumaCon = 0, validosCon = 0, mayorCon = 0, menorCon = 0;
        double promedio = 0, promedioCon = 0;
        String nivel = "", estado = "", repetir = "";
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 500;
            System.out.print("Ingrese la cantidad de conductores: ");
            cantConductores = sc.nextInt();
            while (cantConductores <= 0) {
                System.out.print("Conductores debe ser mayor que 0. Intente de nuevo: ");
                cantConductores = sc.nextInt();
            }
            for (con = 1; con <= cantConductores; con++) {
                sumaCon = 0;
                validosCon = 0;
                mayorCon = 0;
                menorCon = 500;
                System.out.println("Conductor " + con);
                for (reg = 1; reg <= 5; reg++) {
                    System.out.print("Conductor " + con + " - Registro " + reg + ": ingrese distancia en km: ");
                    distancia = sc.nextInt();
                    while (distancia < 1 || distancia > 500) {
                        System.out.print("Dato inválido, la distancia debe estar entre 1 y 500 km: ");
                        rechazados = rechazados + 1;
                        System.out.println("Ingrese nuevamente la distancia en km: ");
                        distancia = sc.nextInt();
                    }
                    validos = validos + 1;
                    validosCon = validosCon + 1;
                    sumaCon = sumaCon + distancia;
                    sumaGeneral = sumaGeneral + distancia;
                    if (distancia > mayor) {
                        mayor = distancia;
                    }
                    if (distancia < menor) {
                        menor = distancia;
                    }
                    if (distancia > mayorCon) {
                        mayorCon = distancia;
                    }
                    if (distancia < menorCon) {
                        menorCon = distancia;
                    }
                    if (distancia >= 300) {
                        System.out.println("Viaje Largo");
                    }
                    if (distancia >= 100){
                        estado = "Normal";
                    } else {
                        estado = "Corto";
                    }
                    if (distancia >= 400) {
                        nivel = "Muy Largo";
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
                            System.out.println("Trayecto minimo");
                        } else {
                            System.out.println("Ruta regular");
                        }
                    }
                    System.out.println("Registro " + reg + ": " + distancia + " km | " + estado + " | " + nivel);
                }
                promedioCon = (double) sumaCon / validosCon;
                System.out.println("--- Resultados del conductor " + con + " ---");
                System.out.println("Válidos: " + validosCon);
                System.out.println("Promedio: " + promedioCon);
                System.out.println("Mayor distancia: " + mayorCon);
                System.out.println("Menor distancia: " + menorCon);
            }
            totalProcesado = validos + rechazados;
            promedio = (double) sumaGeneral / validos;
            if (promedio >= 400){
                nivel = "Muy largo";
            } else if (promedio >= 250){
                nivel = "Largo";
            } else if (promedio >= 100){
                nivel = "Medio";
            } else {
                nivel = "Corto";
            }
            System.out.println("--- Informe Final ---");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Registros Válidos: " + validos);
            System.out.println("Registros Rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor distancia: " + mayor);
            System.out.println("Menor distancia: " + menor);
            System.out.println("Clasificación final: " + nivel);
            System.out.print("Desea repetir la operacion? (s/n): ");
            repetir = sc.next();
        } while (repetir.equals("s") || repetir.equals("S"));
        sc.close();
    }
}