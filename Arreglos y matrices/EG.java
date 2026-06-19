import java.util.Scanner;
public class EG {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] notas = new double[10];
        double suma = 0;
        double mayor = 0, menor = 5.0;
        int posMayor = 0, posMenor = 0;
        int aprobados = 0, reprobados = 0;
        for (int i = 0; i < 10; i++) {
            do {
                System.out.print("Ingrese nota " + (i+1) + " (0.0 - 5.0): ");
                notas[i] = entrada.nextDouble();
            } while (notas[i] < 0.0 || notas[i] > 5.0);
            suma += notas[i];
            if (notas[i] > mayor) {
                mayor = notas[i];
                posMayor = i;
            }
            if (notas[i] < menor) {
                menor = notas[i];
                posMenor = i;
            }
            if (notas[i] >= 3.0) aprobados++;
            else reprobados++;
        }
        double promedio = suma / 10;
        System.out.printf("Promedio del grupo: %.2f%n", promedio);
        System.out.printf("Nota más alta: %.2f | Posición: %d%n", mayor, posMayor);
        System.out.printf("Nota más baja: %.2f | Posición: %d%n", menor, posMenor);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);
        entrada.close();
    }
}
