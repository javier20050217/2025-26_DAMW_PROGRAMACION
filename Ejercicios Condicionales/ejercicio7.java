import java.util.Scanner;
public class ejercicio7 {
        public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        System.out.println("Dime tres numeros");

        System.out.print("Dime el primer numero: ");
        int num1 = salchipapa.nextInt();

        System.out.print("Dime el segundo numero: ");
        int num2 = salchipapa.nextInt();

        System.out.print("Dime el tercer numero: ");
        int num3 = salchipapa.nextInt();

        if(num1 == num2 && num1 == num3) {
            System.out.print("Los tres numeros son iguales");
        } else if(num1 > num2 && num1 > num3) {
            System.out.printf("%d es mas grande que %d y %d ", num1, num2, num3);
        } else if(num2 > num1 && num2 > num3) {
            System.out.printf("%d es mas grande que %d y %d ", num2, num1, num3);
        } else {
            System.out.printf("%d es mas grande que %d y %d", num3, num1, num2);
        }
    }
}