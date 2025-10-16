import java.util.Scanner;
public class ejercicio5 {
    public static void main(String[] args) {
    Scanner salchipapa = new Scanner(System.in);
    System.out.println("Dime dos numeros");

    System.out.print("Dime el primer numero: ");
    int num1 = salchipapa.nextInt();

    System.out.print("Dime el segundo numero: ");
    int num2 = salchipapa.nextInt();

    if(num1 == num2) {
        System.out.print("No lo puedo ordenar de forma ascendente, porque ambos son el mismo numero.");
    } else if(num1 < num2) {
        System.out.printf("El orden ascendete de estos dos numero es: %d, %d", num1, num2);
    } else {
        System.out.printf("El orden ascendete de estos dos numero es: %d, %d", num2, num1);
    }
    }
}