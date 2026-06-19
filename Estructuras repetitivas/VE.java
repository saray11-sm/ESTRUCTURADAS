import java.util.Scanner;
public class VE {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int edad = 0;
        while (true) {
            System.out.print("Ingrese su edad (entre 1 y 120): ");
            edad = entrada.nextInt();
            if (edad >= 1 && edad <= 120) {
                break;
            } else {
                System.out.println("Error: La edad debe estar entre 1 y 120. Intente nuevamente.");
            }
        }
        if (edad >= 1 && edad <= 12) {
            System.out.println("Etapa de vida: Niñez");
        } else if (edad >= 13 && edad <= 17) {
            System.out.println("Etapa de vida: Adolescencia");
        } else if (edad >= 18 && edad <= 25) {
            System.out.println("Etapa de vida: Juventud");
        } else if (edad >= 26 && edad <= 59) {
            System.out.println("Etapa de vida: Adultez");
        } else {
            System.out.println("Etapa de vida: Tercera edad");
        }
        entrada.close();
    }
}