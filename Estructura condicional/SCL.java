import java.util.Scanner;
public class SCL {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
    System.out.print("Ingrese la nota numérica (entre 0.0 y 5.0): ");
        double nota = entrada.nextDouble();
        if (nota >= 4.6 && nota <= 5.0) {
            System.out.println("Calificación: A - Excelente");
        } else if (nota >= 4.0 && nota < 4.6) {
            System.out.println("Calificación: B - Sobresaliente");
        } else if (nota >= 3.5 && nota < 4.0) {
            System.out.println("Calificación: C - Aceptable");
        } else if (nota >= 3.0 && nota < 3.5) {
            System.out.println("Calificación: D - Aprobado mínimo");
        } else if (nota >= 0.0 && nota < 3.0) {
            System.out.println("Calificación: F - Reprobado");
        } else {
            System.out.println("Error: La nota debe estar entre 0.0 y 5.0");
        }
        entrada.close();
    }
}
