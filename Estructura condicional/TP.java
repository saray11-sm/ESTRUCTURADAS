import java.util.Scanner;
public class TP {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese tipo de vehiculo (1=Moto, 2=Carro, 3=Camioneta): ");
        int tipo = entrada.nextInt();
        System.out.print("Ingrese numero de horas de permanencia: ");
        int horas = entrada.nextInt();
        int total = 0;
        switch(tipo) {
            case 1:
                total = 2000 + (horas - 1) * 1500;
                System.out.println("Total a pagar: $" + total);
                break;
            case 2:
                total = 4000 + (horas - 1) * 3000;
                System.out.println("Total a pagar: $" + total);
                break;
            case 3:
                total = 5000 + (horas - 1) * 4000;
                System.out.println("Total a pagar: $" + total);
                break;
            default:
                System.out.println("La opcion no es valida");
        }
        entrada.close();
    }
}