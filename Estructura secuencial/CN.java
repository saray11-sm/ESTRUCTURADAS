import java.util.Scanner;
public class CN {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // 1. Leer datos del empleado
        System.out.print("Ingrese el nombre del empleado: ");
        String nombre = entrada.nextLine();
        
        System.out.print("Ingrese las horas trabajadas en la semana: ");
        double horas = entrada.nextDouble();
        
        System.out.print("Ingrese el valor de la hora: ");
        double valorHora = entrada.nextDouble();
        
        // 2. Cálculos
        double salarioBruto = horas * valorHora;       // Salario bruto
        double descuentoSS = salarioBruto * 0.08;      // 8% Seguridad Social
        double descuentoRet = salarioBruto * 0.05;     // 5% Retención en la fuente
        double salarioNeto = salarioBruto - descuentoSS - descuentoRet; // Salario final
        
        // 3. Imprimir resultados con formato exacto
        System.out.println("Empleado:         " + nombre);
        System.out.println("Horas trabajadas: " + horas);
        System.out.printf("Salario bruto:    $ %.2f%n", salarioBruto);
        System.out.printf("Descuento SS (8%%): $ %.2f%n", descuentoSS);
        System.out.printf("Retención (5%%):   $ %.2f%n", descuentoRet);
        System.out.printf("Salario neto:     $ %.2f%n", salarioNeto);
        
        entrada.close();
    }
}
