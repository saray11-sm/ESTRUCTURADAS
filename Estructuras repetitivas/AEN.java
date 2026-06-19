import java.util.Scanner;
public class AEN {
    public static void main(String[] args) {
        int numeroSecreto = (int) (Math.random() * 100) + 1;
        int intentos = 0;
        int intentoUsuario = 0;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Adivina el número (entre 1 y 100):");
        while (intentoUsuario != numeroSecreto) {
            System.out.print("Intento " + (intentos + 1) + ": ");
            intentoUsuario = entrada.nextInt();
            intentos++;
            if (intentoUsuario < numeroSecreto) {
                System.out.println("El número es mayor.");
            } else if (intentoUsuario > numeroSecreto) {
                System.out.println("El número es menor.");
            } else {
                System.out.println("¡Correcto! Lo lograste en " + intentos + " intentos.");
            }
        }
        entrada.close();
    }
}