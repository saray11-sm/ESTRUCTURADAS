import java.util.Scanner;
public class APF {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
       
        System.out.print("Ingrese la base del rectángulo: ");
        double base = entrada.nextDouble();
        
        System.out.print("Ingrese la altura del rectángulo: ");
        double altura = entrada.nextDouble();
        
        
        System.out.print("Ingrese el radio del círculo: ");
        double radio = entrada.nextDouble();
        
       
        double areaRectangulo = base * altura;
        double perimetroRectangulo = 2 * (base + altura);
        
        
        double areaCirculo = Math.PI * Math.pow(radio, 2); 
        double circunferencia = 2 * Math.PI * radio;       
        
        
        System.out.println("=== Resultados Rectángulo ===");
        System.out.printf("Área:      %.2f%n", areaRectangulo);
        System.out.printf("Perímetro: %.2f%n", perimetroRectangulo);
        
        System.out.println("=== Resultados Círculo ===");
        System.out.printf("Área:           %.2f%n", areaCirculo);
        System.out.printf("Circunferencia: %.2f%n", circunferencia);
        
        entrada.close();
    }
}
