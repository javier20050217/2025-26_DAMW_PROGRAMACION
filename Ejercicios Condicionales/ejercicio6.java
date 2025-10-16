import java.util.Scanner;
public class ejercicio6 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        System.out.println("Dime dos numeros");

        System.out.print("Dime el primer numero: ");
        int num1 = salchipapa.nextInt();

        System.out.print("Dime el segundo numero: ");
        int num2 = salchipapa.nextInt();

        if(num1 == num2) {
            System.out.print("Ambos numeros son iguales");
        } else if(num1 > num2) {
            System.out.printf("%d es mas grande que %d", num1, num2);
        } else {
            System.out.printf("%d es mas grande que %d", num2, num1);
        }
    }
}