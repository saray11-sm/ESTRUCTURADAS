import java.util.Scanner;
public class IA {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int n;
        do {
            System.out.print("Ingrese el tamaño del arreglo (máximo 20): ");
            n = entrada.nextInt();
        } while (n < 1 || n > 20);
        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            arreglo[i] = entrada.nextInt();
        }
        System.out.print("Original: ");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        for (int i = 0; i < n / 2; i++) {
            int temp = arreglo[i];
            arreglo[i] = arreglo[n - 1 - i];
            arreglo[n - 1 - i] = temp;
        }
        System.out.print("\nInvertido: ");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        entrada.close();
    }
}