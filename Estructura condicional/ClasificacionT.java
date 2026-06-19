import java.util.Scanner;
public class CT {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese la longitud del primer lado: ");
        double lado1 = entrada.nextDouble();
        System.out.print("Ingrese la longitud del segundo lado: ");
        double lado2 = entrada.nextDouble();
        System.out.print("Ingrese la longitud del tercer lado: ");
        double lado3 = entrada.nextDouble();
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            System.out.println("Las longitudes deben ser valores positivos");
        } else if ((lado1 + lado2 > lado3) && (lado1 + lado3 > lado2) && (lado2 + lado3 > lado1)) {
            if (lado1 == lado2 && lado2 == lado3) {
                System.out.println("El triángulo es Equilátero");
            } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
                System.out.println("El triángulo es Isósceles");
            } else {
                System.out.println("El triángulo es Escaleno");
            }
        } else {
            System.out.println("Las longitudes no forman un triángulo válido");
        }
        entrada.close();
    }
}