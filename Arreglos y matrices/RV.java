import java.util.Scanner;
public class RV {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[][] ventas = new double[4][3];
        for (int sucursal = 0; sucursal < 4; sucursal++) {
            for (int producto = 0; producto < 3; producto++) {
                System.out.print("Ingrese venta de sucursal " + (sucursal + 1) + ", producto " + (producto + 1) + ": ");
                ventas[sucursal][producto] = entrada.nextDouble();
            }
        }
        System.out.println("--- Ventas por sucursal ---");
        for (int i = 0; i < 4; i++) {
            double totalSucursal = 0;
            for (int j = 0; j < 3; j++) {
                totalSucursal += ventas[i][j];
            }
            System.out.printf("Sucursal %d: $ %.0f%n", (i + 1), totalSucursal);
        }
        System.out.println("--- Ventas por producto ---");
        for (int j = 0; j < 3; j++) {
            double totalProducto = 0;
            for (int i = 0; i < 4; i++) {
                totalProducto += ventas[i][j];
            }
            System.out.printf("Producto %d: $ %.0f%n", (j + 1), totalProducto);
        }
        double mayorVenta = ventas[0][0];
        int sucursalMayor = 1;
        int productoMayor = 1;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if (ventas[i][j] > mayorVenta) {
                    mayorVenta = ventas[i][j];
                    sucursalMayor = i + 1;
                    productoMayor = j + 1;
                }
            }
        }
        System.out.printf("La venta mayor fue de $ %.0f, en la sucursal %d, producto %d%n", mayorVenta, sucursalMayor, productoMayor);
        entrada.close();
    }
}