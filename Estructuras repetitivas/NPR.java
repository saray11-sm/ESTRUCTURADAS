import java.util.Scanner;
public class NPR {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese el valor de a (menor que b): ");
        int a = entrada.nextInt();
        System.out.print("Ingrese el valor de b (mayor que a): ");
        int b = entrada.nextInt();
        int cantidadPrimos = 0;
        int sumaPrimos = 0;
        System.out.print("Primos entre " + a + " y " + b + ": ");
        for (int numero = a; numero <= b; numero++) {
            if (numero < 2) {
                continue;
            }
            int divisor = 2;
            boolean esPrimo = true;
            while (divisor <= Math.sqrt(numero)) {
                if (numero % divisor == 0) {
                    esPrimo = false;
                    break;
                }
                divisor++;
            }
            if (esPrimo) {
                cantidadPrimos++;
                sumaPrimos += numero;
                System.out.print(numero + ", ");
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + cantidadPrimos);
        System.out.println("Suma: " + sumaPrimos);
        entrada.close();
    }
}