import java.util.Scanner;
public class ape10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantClientes, tipoProducto, cantidad;
        float precio= 0, valorPagar = 0;
        float totalRecaudado = 0;
        String nombre;
        System.out.println("Ingrese la cantidad de clientes:");
        cantClientes = sc.nextInt();
        while (cantClientes <= 0) {
            System.out.println("Debe ser mayor que 0. Intente de nuevo:");
            cantClientes = sc.nextInt();
        }
        sc.nextLine();
        for (int cli = 1; cli <= cantClientes; cli++) {
            System.out.println("Cliente " + cli + ": ingrese el nombre");
            nombre = sc.nextLine();

            System.out.println("Ingrese el tipo de producto (1 = Café, 2 = Sándwich, 3 = Jugo natural)");
            tipoProducto = sc.nextInt();
            while (tipoProducto < 1 || tipoProducto > 3) {
                System.out.println("Producto inválido, ingrese 1, 2 o 3");
                tipoProducto = sc.nextInt();
            }
            System.out.println("Ingrese la cantidad de productos");
            cantidad = sc.nextInt();
            while (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que 0. Intente de nuevo:");
                cantidad = sc.nextInt();
            }
            sc.nextLine();
            if (tipoProducto == 1) {
                precio = 1.50f;
            } else if (tipoProducto == 2) {
                precio = 2.50f;
            } else {
                precio = 2.00f;
            }
            valorPagar = precio * cantidad;
            System.out.println("Cliente " + nombre + ": valor a pagar $" + valorPagar);
            totalRecaudado = totalRecaudado + valorPagar;
        }
        System.out.println("Total recaudado: $" + totalRecaudado);
        sc.close();
    }
}