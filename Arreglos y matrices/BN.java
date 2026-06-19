import java.util.Scanner;
public class BN {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombres = new String[8];
        for (int i = 0; i < 8; i++) {
            System.out.print("Ingrese el nombre del paciente " + (i + 1) + ": ");
            nombres[i] = entrada.nextLine();
        }
        System.out.print("Ingrese el nombre a buscar: ");
        String nombreBuscar = entrada.nextLine();
        boolean encontrado = false;
        int posicion = -1;
        for (int i = 0; i < 8; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscar)) {
                encontrado = true;
                posicion = i;
                break;
            }
        }
        if (encontrado) {
            System.out.println("El nombre existe en la posición: " + posicion);
        } else {
            System.out.println("El nombre no fue encontrado en la base de datos.");
        }
        entrada.close();
    }
}