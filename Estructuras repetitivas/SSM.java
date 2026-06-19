import java.util.Scanner;
public class SSM {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
    System.out.print("Ingrese el valor de n: ");
        int n = entrada.nextInt();
        int sumaNaturales = 0;
        int sumaPares = 0;
        int sumaCuadrados = 0;
        for (int i = 1; i <= n; i++) {
            sumaNaturales += i;
            sumaPares += 2 * i;
            sumaCuadrados += i * i;
        }
        int formulaNaturales = n * (n + 1) / 2;
        int formulaPares = n * (n + 1);
        int formulaCuadrados = n * (n + 1) * (2 * n + 1) / 6;
    System.out.println("=== Suma de los primeros " + n + " números naturales ===");
    System.out.println("Resultado ciclo: " + sumaNaturales);
    System.out.println("Fórmula cerrada: " + formulaNaturales);
    System.out.println("¿Coinciden? " + (sumaNaturales == formulaNaturales ? "Sí" : "No"));
    System.out.println("=== Suma de los primeros " + n + " números pares ===");
    System.out.println("Resultado ciclo: " + sumaPares);
    System.out.println("Fórmula cerrada: " + formulaPares);
    System.out.println("¿Coinciden? " + (sumaPares == formulaPares ? "Sí" : "No"));
    System.out.println("=== Suma de los primeros " + n + " cuadrados perfectos ===");
    System.out.println("Resultado ciclo: " + sumaCuadrados);
    System.out.println("Fórmula cerrada: " + formulaCuadrados);
    System.out.println("¿Coinciden? " + (sumaCuadrados == formulaCuadrados ? "Sí" : "No"));
        entrada.close();
    }
}