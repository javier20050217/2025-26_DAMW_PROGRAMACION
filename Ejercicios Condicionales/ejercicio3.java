import java.util.Scanner;
public class ejercicio3 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        System.out.println("Dime dos numeros");
        
        System.out.println("Dime el primer numero: ");
        double num1 = salchipapa.nextInt();

        System.out.println("Dime el segundo numero: ");
        double num2 = salchipapa.nextInt();
        
        if(num1 == num2) {
            System.out.print("Ambos numeros son iguales.");
        } else if(num1 > num2) {
            System.out.printf("%.2f es mas grande que %.2f", num1, num2);
        } else {
            System.out.printf("%.2f es mas grande que %.2f", num2, num1);
        } 
    }
}