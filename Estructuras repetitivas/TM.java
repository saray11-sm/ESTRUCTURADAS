import java.util.Scanner;
public class TM {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        int n = entrada.nextInt();
        System.out.println("Tabla de multiplicar del " + n + ":");
        for (int i = 1; i <= 12; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
        System.out.println("Tablas de multiplicar del 1 al " + n + ":");
        for (int numero = 1; numero <= n; numero++) {
            for (int multiplicador = 1; multiplicador <= 12; multiplicador++) {
                System.out.printf("%4d", numero * multiplicador);
            }
            System.out.println();
        }
        entrada.close();
    }
}