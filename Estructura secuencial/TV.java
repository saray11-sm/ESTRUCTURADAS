import java.util.Scanner;
public class TV {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    System.out.print("Ingrese la cantidad total de minutos: ");
         int minutosTotales = entrada.nextInt();
         int horas = minutosTotales / 60;
         int minutosRestantes = minutosTotales % 60;
         int segundos = 0;
         int totalSegundos = minutosTotales * 60;
     System.out.println("Tiempo ingresado: " + minutosTotales + " minutos");
     System.out.println("Equivale a: " + horas + " horas, " + minutosRestantes + " minutos, " + segundos + " segundos");
     System.out.println("En segundos: " + totalSegundos + " segundos");
        entrada.close();
    }
}