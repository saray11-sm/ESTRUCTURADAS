import java.util.Scanner;
public class PP {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
    System.out.print("Ingrese la nota del primer parcial: ");
        double nota1 = entrada.nextDouble();
    System.out.print("Ingrese la nota del segundo parcial: ");
        double nota2 = entrada.nextDouble();
    System.out.print("Ingrese la nota del examen final: ");
        double notaFinal = entrada.nextDouble();
        double definitiva = (nota1 * 0.30) + (nota2 * 0.30) + (notaFinal * 0.40);
    System.out.printf("Nota definitiva: %.2f%n", definitiva);
        String resultado = (definitiva >= 3.0) ? "Aprueba la asignatura" : "Reprueba la asignatura";
    System.out.println(resultado);
        entrada.close();
    }
}
