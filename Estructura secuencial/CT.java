import java.util.Scanner;
public class CT {
    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 System.out.println("ingrese la temperatura en grados Celcius");
 double C = es.nextDouble();

 double F = (C * 9.0/5.0) + 32;
 double K = C + 273.15;

     System.out.printf("Celsius: % .2f °C%n",C);
     System.out.printf("Fahremheit: % .2f °f%n",F);
     System.out.printf("Kelvin: % .2f °k%n",K);

     es.close();
    }
    
}